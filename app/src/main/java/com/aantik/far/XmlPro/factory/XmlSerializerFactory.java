package com.aantik.far.XmlPro.factory;

import android.os.Build;
import android.util.Xml;

import org.xmlpull.v1.XmlSerializer;

import java.lang.reflect.Constructor;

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

public class XmlSerializerFactory {

    public static XmlSerializer createSerializer(boolean isBinary) throws Exception {
        if (!isBinary) {
            return Xml.newSerializer();
        }
        String className = Build.VERSION.SDK_INT >= 34 ? "com.android.modules.utils.BinaryXmlSerializer" : "com.android.internal.util.BinaryXmlSerializer";
        Constructor<?> c = Class.forName(className).getDeclaredConstructor();
        c.setAccessible(true);
        return (XmlSerializer) c.newInstance();
    }
}