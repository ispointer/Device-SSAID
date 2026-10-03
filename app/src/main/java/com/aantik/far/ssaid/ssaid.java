package com.aantik.far.ssaid;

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

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;

import com.aantik.far.XmlPro.XmlProcessor;
import com.aantik.far.XmlPro.model.Setting;
import com.aantik.far.XmlPro.model.SettingsDoc;
import com.aantik.far.command.cmd;

import org.lsposed.hiddenapibypass.HiddenApiBypass;

import java.io.File;
import java.io.FileOutputStream;

public class ssaid {

    public ssaid(String id, String pkg) {
        this(null, id, pkg, true, false);
    }

    public ssaid(Context context, String id, String pkg, boolean instantApply, boolean clearData) {
        Editor(context, id, pkg, instantApply, clearData);
    }

    public static String Editor(Context context, String id, String pkg, boolean instantApply, boolean clearData) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                HiddenApiBypass.addHiddenApiExemptions("L");
            }

            String base64Content = cmd.run("base64 " + "/data/system/users/0/settings_ssaid.xml", String.class);
            if (base64Content != null && !base64Content.trim().isEmpty()) {
                byte[] raw = Base64.decode(base64Content.trim(), Base64.DEFAULT);

                XmlProcessor<SettingsDoc> processor = XmlProcessor.forSsaid();
                SettingsDoc doc = processor.decode(raw);

                Setting target = null;
                for (Setting s : doc.getItems()) {
                    if (pkg != null && pkg.equals(s.pkg)) {
                        target = s;
                        break;
                    }
                }

                if (target != null) {
                    target.value = id;
                    byte[] out = processor.encode(doc);

                    File tmp = File.createTempFile("ssaid_tmp", ".xml");
                    try (FileOutputStream fos = new FileOutputStream(tmp)) {
                        fos.write(out);
                    }

                    cmd.run("cat " + tmp.getAbsolutePath() + " > " + "/data/system/users/0/settings_ssaid.xml", String.class);
                    tmp.delete();
                }
            }

            if (instantApply && context != null) {
                refreshInstantSsaidCache(context, pkg, id);
            }

            if (clearData) {
                cmd.run("am force-stop " + pkg + " && pm clear " + pkg, String.class);
            } else {
                cmd.run("am force-stop " + pkg, String.class);
            }

            return id;
        } catch (Throwable e) {
            return null;
        }
    }

    public static void refreshInstantSsaidCache(Context context, String pkg, String newId) {
        try {
            Uri uri = Uri.parse("content://settings");
            Bundle extras = new Bundle();
            extras.putString("package_name", pkg);
            extras.putString("expected_id", newId);
            extras.putInt("user_id", 0);

            Bundle response = context.getContentResolver().call(uri, "refresh_ssaid_cache", null, extras);
            if (response != null) {
                response.getString("status");
            }
        } catch (Throwable ignored) {
            /// Ops
        }
    }
}
