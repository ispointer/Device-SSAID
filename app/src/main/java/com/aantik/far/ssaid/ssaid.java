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

import android.os.Build;
import android.util.Base64;
import android.util.Log;

import com.aantik.far.XmlPro.XmlProcessor;
import com.aantik.far.XmlPro.model.Setting;
import com.aantik.far.XmlPro.model.SettingsDoc;
import com.aantik.far.command.cmd;

import org.lsposed.hiddenapibypass.HiddenApiBypass;

import java.io.File;
import java.io.FileOutputStream;

public class ssaid {

    public static String TAG = "ANTIK";
    private static final String SSAID_PATH = "/data/system/users/0/settings_ssaid.xml";

    public ssaid(String id, String pkg) {
        Log.d(TAG, "ssaid " + id + " " + pkg);
        Editor(id, pkg);
    }

    public static String Editor(String id, String pkg) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                HiddenApiBypass.addHiddenApiExemptions("L");
            }

            String base64Content = cmd.run("base64 " + SSAID_PATH, String.class);
            if (base64Content == null || base64Content.trim().isEmpty()) {
                Log.e(TAG, "Failed to read ssaid xml via cmd");
                return null;
            }

            byte[] raw = Base64.decode(base64Content.trim(), Base64.DEFAULT);
            Log.d(TAG, "Raw bytes length: " + (raw != null ? raw.length : 0));

            XmlProcessor<SettingsDoc> processor = XmlProcessor.forSsaid();
            SettingsDoc doc = processor.decode(raw);
            Log.d(TAG, "Parsed version=" + doc.getVersion() + " items=" + doc.getItems().size());

            Setting target = null;
            for (Setting s : doc.getItems()) {
                if (pkg != null && pkg.equals(s.pkg)) {
                    target = s;
                    break;
                }
            }

            if (target == null) {
                Log.e(TAG, "Package not found in settings_ssaid.xml: " + pkg);
                return null;
            }

            Log.d(TAG, "old value: " + target.value);
            target.value = id;

            byte[] out = processor.encode(doc);

            File tmp = File.createTempFile("ssaid_tmp", ".xml");
            try (FileOutputStream fos = new FileOutputStream(tmp)) {
                fos.write(out);
            }

            cmd.run("cat " + tmp.getAbsolutePath() + " > " + SSAID_PATH, String.class);

            tmp.delete();

            return id;
        } catch (Throwable e) {
            Log.e(TAG, "Error in Editor", e);
            return null;
        }
    }
}