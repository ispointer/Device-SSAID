package com.aantik.far.command;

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

    public static <A> A run(String command, Class<A> type) throws Exception {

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
        mProcess.waitFor();

        if (type == String.class) {
            return type.cast(mResult.toString());
        }


        /// throw Opps
        throw new IllegalArgumentException("Opps" + type.getName());
    }
}
