package com.aantik.far.XmlPro.factory;

import android.os.Build;
import android.util.Xml;

import org.xmlpull.v1.XmlPullParser;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/*
 * Created by aantik
 * 10/2/2026 10:20 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public class XmlParserFactory {

    public static XmlPullParser createParser(byte[] raw) throws Exception {
        XmlPullParser parser;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            try {
                Method m = Xml.class.getMethod("newBinaryPullParser");
                parser = (XmlPullParser) m.invoke(null);
            } catch (Throwable t) {
                String className = Build.VERSION.SDK_INT >= 34
                        ? "com.android.modules.utils.BinaryXmlPullParser"
                        : "com.android.internal.util.BinaryXmlPullParser";
                Constructor<?> c = Class.forName(className).getDeclaredConstructor();
                c.setAccessible(true);
                parser = (XmlPullParser) c.newInstance();
            }
        } else {
            parser = Xml.newPullParser();
        }
        parser.setInput(new ByteArrayInputStream(raw), null);
        return parser;
    }
}