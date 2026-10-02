package com.aantik.far.command;

import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;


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

public class cmd {
    private static final String TAG = "SSAID_CMD";

    public static <A> A run(String command, Class<A> type) throws Exception {
        Log.d(TAG, "Running command: " + command);
        StringBuilder mResult = new StringBuilder();

        Process mProcess = Runtime.getRuntime().exec(
                new String[]{
                        "su",
                        "-mm",
                        "-c",
                        command
                }
        );

        BufferedReader mReader = new BufferedReader(new InputStreamReader(mProcess.getInputStream()));

        for (;;) {

            String mLine = mReader.readLine();

            if (mLine == null) {
                break;
            }

            mResult.append(mLine);
            mResult.append("\n");
        }

        mReader.close();
        int exitCode = mProcess.waitFor();
        Log.d(TAG, "Command exit code: " + exitCode + ", output length: " + mResult.length());

        if (type == String.class) {
            return type.cast(mResult.toString());
        }


        /// throw Opps
        throw new IllegalArgumentException("Opps" + type.getName());
    }
}
