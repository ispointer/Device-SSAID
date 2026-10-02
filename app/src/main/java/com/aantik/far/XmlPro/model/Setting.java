package com.aantik.far.XmlPro.model;

/*
 * Created by aantik
 * 10/2/2026 9:20 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public class Setting {
    public String id;
    public String name;
    public String pkg;
    public String value;
    public String defaultValue;
    public String tag;
    public boolean defaultSysSet;

    public Setting() {
    }

    public Setting(String id, String name, String pkg, String value, String defaultValue, String tag, boolean defaultSysSet) {
        this.id = id;
        this.name = name;
        this.pkg = pkg;
        this.value = value;
        this.defaultValue = defaultValue;
        this.tag = tag;
        this.defaultSysSet = defaultSysSet;
    }

    @Override
    public String toString() {
        return "Setting{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", pkg='" + pkg + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}