package com.aantik.far.hook;

/*
 * Created by aantik
 * 10/2/2026 6:36 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */

import android.content.ContentProvider;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.os.Binder;
import android.os.Bundle;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class Antik implements IXposedHookLoadPackage {

    private XPreference xPreference;

    @Override
    public void handleLoadPackage(final LoadPackageParam lpparam) throws Throwable {

        if (xPreference == null) {
            xPreference = new XPreference();
        }

        if (!xPreference.isInstantApply()) {
            return;
        }

        if (!"android".equals(lpparam.packageName) || !"android".equals(lpparam.processName)) {
            return;
        }

        try {
            XposedHelpers.findAndHookMethod(
                    "android.content.ContentProvider",
                    lpparam.classLoader,
                    "attachInfo",
                    Context.class,
                    ProviderInfo.class,
                    new XC_MethodHook() {
                        @Override
                        protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                            ContentProvider provider = (ContentProvider) param.thisObject;
                            if (!"com.android.providers.settings.SettingsProvider"
                                    .equals(provider.getClass().getName())) {
                                return;
                            }
                            plantTheHook(provider);
                        }
                    }
            );
        } catch (Throwable ignored) {
        }
    }

    private void plantTheHook(ContentProvider provider) {
        try {
            XposedHelpers.findAndHookMethod(
                    provider.getClass(),
                    "call",
                    String.class, String.class, Bundle.class,
                    new XC_MethodHook() {
                        @Override
                        protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                            interceptCall(provider, param);
                        }
                    }
            );
        } catch (Throwable ignored) {
        }
    }

    private void interceptCall(ContentProvider provider, XC_MethodHook.MethodHookParam param) {
        String method = (String) param.args[0];

        if ("ping_hook".equals(method)) {
            Bundle out = new Bundle();
            out.putString("status", "pong");
            out.putString("version", "antik_instant_1.0");
            param.setResult(out);
            return;
        }

        if (!"refresh_ssaid_cache".equals(method)) {
            return;
        }

        try {
            Bundle extras = (Bundle) param.args[2];
            if (extras == null) return;

            String pkg = extras.getString("package_name");
            String expectedId = extras.getString("expected_id");

            int userId;
            if (extras.containsKey("user_id")) {
                userId = extras.getInt("user_id");
            } else {
                userId = Binder.getCallingUid() / 100000;
            }

            if (pkg == null || expectedId == null) return;

            int uid = resolvePackageUid(provider, pkg, userId);
            insertSsaidSettingLocked(provider, pkg, userId, uid, expectedId);

            Bundle out = new Bundle();
            out.putString("status", "success");
            out.putString("new_id", expectedId);
            out.putBoolean("changed", true);
            param.setResult(out);

        } catch (Throwable t) {
            Bundle out = new Bundle();
            out.putString("status", "failure");
            out.putString("error", t.getMessage());
            param.setResult(out);
        }
    }

    private void insertSsaidSettingLocked(ContentProvider provider, String pkg, int userId, int uid, String value) {
        Object lock = XposedHelpers.getObjectField(provider, "mLock");
        long token = Binder.clearCallingIdentity();
        try {
            synchronized (lock) {
                Object registry = XposedHelpers.getObjectField(provider, "mSettingsRegistry");
                Object settings = getSsaidSettingsLocked(registry, provider, userId);
                if (settings != null) {
                    XposedHelpers.callMethod(
                            settings,
                            "insertSettingLocked",
                            String.valueOf(uid),
                            value,
                            null,
                            true,
                            pkg
                    );
                }
            }
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }

    private Object getSsaidSettingsLocked(Object registry, ContentProvider provider, int userId) {
        int type = resolveSsaidType(registry, provider, userId);
        Object settings = XposedHelpers.callMethod(registry, "getSettingsLocked", type, userId);
        if (settings == null) {
            XposedHelpers.callMethod(registry, "ensureSettingsForUserLocked", userId);
            settings = XposedHelpers.callMethod(registry, "getSettingsLocked", type, userId);
        }
        return settings;
    }

    private int resolveSsaidType(Object registry, ContentProvider provider, int userId) {
        ClassLoader cl = provider.getClass().getClassLoader();
        try {
            Class<?> settingsStateClass = XposedHelpers.findClass("com.android.providers.settings.SettingsState", cl);
            Integer type = getStaticIntOrNull(settingsStateClass, "SETTINGS_TYPE_SSAID");
            if (type != null) return type;
        } catch (Throwable ignored) {}

        Integer type = getStaticIntOrNull(provider.getClass(), "SETTINGS_TYPE_SSAID");
        if (type != null) return type;

        int[] candidates = {3, 4};
        for (int candidate : candidates) {
            try {
                Object setting = XposedHelpers.callMethod(registry, "getSettingLocked", candidate, userId, "userkey");
                if (setting != null) return candidate;
            } catch (Throwable ignored) {}
        }
        return 3;
    }

    private static Integer getStaticIntOrNull(Class<?> clazz, String fieldName) {
        try {
            return XposedHelpers.getStaticIntField(clazz, fieldName);
        } catch (Throwable t) {
            return null;
        }
    }

    private int resolvePackageUid(ContentProvider provider, String pkg, int userId) {
        Object pm = XposedHelpers.getObjectField(provider, "mPackageManager");
        long token = Binder.clearCallingIdentity();
        try {
            return (Integer) XposedHelpers.callMethod(pm, "getPackageUid", pkg, 0L, userId);
        } catch (Throwable t) {
            try {
                return (Integer) XposedHelpers.callMethod(pm, "getPackageUid", pkg, 0, userId);
            } catch (Throwable t2) {
                return 10000;
            }
        } finally {
            Binder.restoreCallingIdentity(token);
        }
    }
}
