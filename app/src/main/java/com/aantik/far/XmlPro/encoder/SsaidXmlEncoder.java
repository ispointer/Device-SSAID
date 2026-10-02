package com.aantik.far.XmlPro.encoder;

import android.os.Build;

import com.aantik.far.XmlPro.factory.XmlSerializerFactory;
import com.aantik.far.XmlPro.model.Setting;
import com.aantik.far.XmlPro.model.SettingsDoc;
import com.aantik.far.XmlPro.util.XmlUtils;

import org.xmlpull.v1.XmlSerializer;

import java.io.ByteArrayOutputStream;

/*
 * Created by aantik
 * 10/2/2026 07:10 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public class SsaidXmlEncoder implements XmlEncoder<SettingsDoc> {

    private static SsaidXmlEncoder instance;

    public static synchronized SsaidXmlEncoder getInstance() {
        if (instance == null) {
            instance = new SsaidXmlEncoder();
        }
        return instance;
    }

    @Override
    public byte[] encode(SettingsDoc doc) throws Exception {
        boolean isBinary = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S;
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        XmlSerializer ser = XmlSerializerFactory.createSerializer(isBinary);

        ser.setOutput(bos, "UTF-8");
        ser.startDocument(null, true);

        ser.startTag(null, "settings");
        XmlUtils.writeAttributeInt(ser, "version", doc.getVersion());

        for (Setting s : doc.getItems()) {
            ser.startTag(null, "setting");
            if (s.id != null) ser.attribute(null, "id", s.id);
            if (s.name != null) ser.attribute(null, "name", s.name);
            XmlUtils.writeValueAttribute(ser, "value", "valueBase64", doc.getVersion(), s.value);
            if (s.pkg != null) ser.attribute(null, "package", s.pkg);

            if (s.defaultValue != null) {
                XmlUtils.writeValueAttribute(ser, "defaultValue", "defaultValueBase64", doc.getVersion(), s.defaultValue);
                XmlUtils.writeAttributeBoolean(ser, "defaultSysSet", s.defaultSysSet);
                XmlUtils.writeValueAttribute(ser, "tag", "tagBase64", doc.getVersion(), s.tag);
            }
            ser.endTag(null, "setting");
        }

        ser.endTag(null, "settings");
        ser.endDocument();
        ser.flush();
        return bos.toByteArray();
    }
}