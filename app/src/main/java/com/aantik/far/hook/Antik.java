package com.aantik.far.hook;

import android.util.Log;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class Antik implements IXposedHookLoadPackage {

    public static final String TAG = "Antik";

    @Override
    public void handleLoadPackage(final LoadPackageParam mParam) throws Throwable {


        if (!mParam.packageName.equals("com.kitty")) { return; }

        XposedHelpers.findAndHookMethod("com.kitty.Caller", mParam.classLoader, "targetMethod", new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam cParam) throws Throwable {

                        XposedBridge.log("hello");

                        Log.d(TAG, "Opps >> " + cParam.args[0]);
                    }
                }
        );
    }
}
