package com.aantik.far.XmlPro.util;

import android.os.Build;
import android.util.Base64;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

import java.lang.reflect.Method;

/*
 * Created by aantik
 * 10/2/2026 6:13 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public class XmlUtils {

    public static String parseAttribute(XmlPullParser parser, String name, String b64Name) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            String val = parser.getAttributeValue(null, name);
            if (val != null) return val;
            String b64 = parser.getAttributeValue(null, b64Name);
            if (b64 == null) return null;
            byte[] bytes = Base64.decode(b64, Base64.DEFAULT);
            StringBuilder sb = new StringBuilder(bytes.length / 2);
            for (int i = 0; i + 1 < bytes.length; i += 2) {
                sb.append((char) (((bytes[i] & 0xff) << 8) | (bytes[i + 1] & 0xff)));
            }
            return sb.toString();
        }
        String val = parser.getAttributeValue(null, name);
        return "null".equals(val) ? null : val;
    }

    public static void writeValueAttribute(XmlSerializer ser, String name, String b64Name, int version, String value) throws Exception {
        if (version >= 121) {
            if (value == null) return;
            if (isValidXmlChars(value)) {
                ser.attribute(null, name, value);
            } else {
                byte[] bytes = utf16Bytes(value);
                ser.attribute(null, b64Name, Base64.encodeToString(bytes, Base64.NO_WRAP));
            }
        } else {
            ser.attribute(null, name, value == null ? "null" : value);
        }
    }

    public static boolean isValidXmlChars(String s) {
        if (s == null) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean ok = (c >= 0x20 && c < 0xd800) || (c >= 0xe000 && c < 0xfffe);
            if (!ok) return false;
        }
        return true;
    }

    public static byte[] utf16Bytes(String s) {
        if (s == null) return new byte[0];
        byte[] b = new byte[s.length() * 2];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            b[i * 2] = (byte) (c >> 8);
            b[i * 2 + 1] = (byte) c;
        }
        return b;
    }

    public static void writeAttributeInt(XmlSerializer ser, String name, int value) throws Exception {
        try {
            Method m = ser.getClass().getMethod("attributeInt", String.class, String.class, int.class);
            m.invoke(ser, null, name, value);
        } catch (Exception e) {
            ser.attribute(null, name, String.valueOf(value));
        }
    }

    public static void writeAttributeBoolean(XmlSerializer ser, String name, boolean value) throws Exception {
        try {
            Method m = ser.getClass().getMethod("attributeBoolean", String.class, String.class, boolean.class);
            m.invoke(ser, null, name, value);
        } catch (Exception e) {
            ser.attribute(null, name, String.valueOf(value));
        }
    }
}