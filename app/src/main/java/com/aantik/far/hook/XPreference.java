package com.aantik.far.hook;

/*
 * Created by aantik
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */

import de.robv.android.xposed.XSharedPreferences;

public class XPreference {

    public static final String PACKAGE_NAME = "com.aantik.far";
    public static final String PREFS_NAME = "ssaid_prefs";

    public static final String KEY_INSTANT_APPLY = "instant_apply";
    public static final String KEY_CLEAR_DATA = "clear_data";

    private final XSharedPreferences xSharedPreferences;

    public XPreference() {
        this.xSharedPreferences = new XSharedPreferences(PACKAGE_NAME, PREFS_NAME);
        this.xSharedPreferences.makeWorldReadable();
    }

    public boolean isInstantApply() {
        xSharedPreferences.reload();
        return xSharedPreferences.getBoolean(KEY_INSTANT_APPLY, true);
    }

    public boolean isClearData() {
        xSharedPreferences.reload();
        return xSharedPreferences.getBoolean(KEY_CLEAR_DATA, false);
    }
}