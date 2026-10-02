package com.aantik.far.XmlPro.model;

import java.util.ArrayList;
import java.util.List;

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
public class SettingsDoc {
    private int version = -1;
    private final List<Setting> items = new ArrayList<>();

    public SettingsDoc() {
    }

    public SettingsDoc(int version) {
        this.version = version;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public List<Setting> getItems() {
        return items;
    }

    public void addItem(Setting setting) {
        this.items.add(setting);
    }
}