package com.aantik.far;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/*
 * Created by aantik
 * 10/2/2026 11:23 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public class Яeflector {

    Яeflector()
    {
        throw new UnsupportedOperationException("Яeflector  Oooops !");
    }

    public static <T> T get(Object obj, String field) throws Exception {
        Field arroll = obj.getClass().getDeclaredField(field);
        arroll.setAccessible(true);
        Object value = arroll.get(obj);
        return (T) value;
    }

    public static <T> T invoke(Object obj, String method) throws Exception {
        Method arroll = obj.getClass().getDeclaredMethod(method);
        arroll.setAccessible(true);
        return (T) arroll.invoke(obj);
    }

}
