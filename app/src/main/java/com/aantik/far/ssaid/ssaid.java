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

import android.util.Log;
import com.aantik.far.command.cmd;

public class ssaid
{

    public static String TAG = "ANTIK";

     public ssaid(String id, String pkg) {
         Log.d(TAG, "ssaid " + id + " " + pkg);
         Editor(id, pkg);
    }

    public static String Editor(String id, String pkg) {
        try {
            String Ctx = cmd.run("cat " + "/data/system/users/0/settings_ssaid.xml", String.class);
            Log.d(TAG, "Editor " + Ctx);
            return Ctx;
        } catch (Exception e) {
            return null;
        }
    }

}
