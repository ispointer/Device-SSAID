package com.aantik.far.bypass;

import android.util.Xml;

import com.aantik.far.Яeflector;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/*
 * Created by aantik
 * 10/2/2026 11:49 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */

public class pass {

    public static Object getUnsafe() {
        try {
            return Яeflector.getStatic("sun.misc.Unsafe", "theUnsafe");
        } catch (Throwable t) {
            return null;
        }
    }

    public static XmlSerializer getBinaryXmlSerializer() {
        try {
            return Яeflector.newInstance("com.android.modules.utils.BinaryXmlSerializer");
        } catch (Throwable t) {
            return null;
        }
    }

    public static XmlSerializer getInternalBinaryXmlSerializer() {
        try {
            return Яeflector.newInstance("com.android.internal.util.BinaryXmlSerializer");
        } catch (Throwable t) {
            return null;
        }
    }

    public static XmlSerializer getFastXmlSerializer() {
        try {
            return Яeflector.newInstance("com.android.internal.util.FastXmlSerializer");
        } catch (Throwable t) {
            return null;
        }
    }

    public static XmlSerializer getSerializer() {
        XmlSerializer serializer = getBinaryXmlSerializer();
        if (serializer != null) {
            return serializer;
        }

        serializer = getInternalBinaryXmlSerializer();
        if (serializer != null) {
            return serializer;
        }

        serializer = getFastXmlSerializer();
        if (serializer != null) {
            return serializer;
        }

        return Xml.newSerializer();
    }

    public static XmlPullParser getBinaryXmlPullParser() {
        try {
            return Яeflector.newInstance("com.android.modules.utils.BinaryXmlPullParser");
        } catch (Throwable t) {
            return null;
        }
    }

    public static XmlPullParser getInternalBinaryXmlPullParser() {
        try {
            return Яeflector.newInstance("com.android.internal.util.BinaryXmlPullParser");
        } catch (Throwable t) {
            return null;
        }
    }

    public static XmlPullParser getPullParser() {
        XmlPullParser parser = getBinaryXmlPullParser();
        if (parser != null) {
            return parser;
        }

        parser = getInternalBinaryXmlPullParser();
        if (parser != null) {
            return parser;
        }

        return Xml.newPullParser();
    }

    public static XmlPullParser parse(InputStream is) throws Exception {
        XmlPullParser parser = getPullParser();
        parser.setInput(is, StandardCharsets.UTF_8.name());
        return parser;
    }

    public static XmlPullParser parse(File file) throws Exception {
        return parse(new FileInputStream(file));
    }

    public static XmlSerializer createSerializer(OutputStream os) throws Exception {
        XmlSerializer serializer = getSerializer();
        serializer.setOutput(os, StandardCharsets.UTF_8.name());
        return serializer;
    }

    public static XmlSerializer createSerializer(File file) throws Exception {
        return createSerializer(new FileOutputStream(file));
    }
}
