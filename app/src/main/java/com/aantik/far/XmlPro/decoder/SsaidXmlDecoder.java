package com.aantik.far.XmlPro.decoder;

import com.aantik.far.XmlPro.factory.XmlParserFactory;
import com.aantik.far.XmlPro.model.Setting;
import com.aantik.far.XmlPro.model.SettingsDoc;
import com.aantik.far.XmlPro.util.XmlUtils;

import org.xmlpull.v1.XmlPullParser;

/*
 * Created by aantik
 * 10/2/2026 05:43 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public class SsaidXmlDecoder implements XmlDecoder<SettingsDoc> {

    private static SsaidXmlDecoder instance;

    public static synchronized SsaidXmlDecoder getInstance() {
        if (instance == null) {
            instance = new SsaidXmlDecoder();
        }
        return instance;
    }

    @Override
    public SettingsDoc decode(byte[] rawData) throws Exception {
        XmlPullParser parser = XmlParserFactory.createParser(rawData);
        SettingsDoc doc = new SettingsDoc();

        int ev;
        while ((ev = parser.next()) != XmlPullParser.END_DOCUMENT) {
            if (ev != XmlPullParser.START_TAG) continue;
            String tagName = parser.getName();

            if ("settings".equals(tagName)) {
                String v = parser.getAttributeValue(null, "version");
                doc.setVersion(v == null ? -1 : Integer.parseInt(v));
            } else if ("setting".equals(tagName)) {
                Setting s = new Setting();
                s.id = parser.getAttributeValue(null, "id");
                s.name = parser.getAttributeValue(null, "name");
                s.pkg = parser.getAttributeValue(null, "package");
                s.value = XmlUtils.parseAttribute(parser, "value", "valueBase64");
                s.defaultValue = XmlUtils.parseAttribute(parser, "defaultValue", "defaultValueBase64");
                String dss = parser.getAttributeValue(null, "defaultSysSet");
                s.defaultSysSet = Boolean.parseBoolean(dss);
                s.tag = XmlUtils.parseAttribute(parser, "tag", "tagBase64");
                doc.addItem(s);
            }
        }
        return doc;
    }
}