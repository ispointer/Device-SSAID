package com.aantik.far;

import java.lang.reflect.Constructor;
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

    private static boolean unsealed = false;

    static {
     //   unseal();
    }

    Яeflector() {
        throw new UnsupportedOperationException("Яeflector  Oooops !");
    }

//    public synchronized static boolean unseal() {
//        if (unsealed) return true;
//        try {
//            Method forName = Class.class.getDeclaredMethod("forName", String.class);
//            Method getDeclaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
//
//            Class<?> vmRuntimeClass = (Class<?>) forName.invoke(null, "dalvik.system.VMRuntime");
//            Method getRuntime = (Method) getDeclaredMethod.invoke(vmRuntimeClass, "getRuntime", new Class[0]);
//            Method setHiddenApiExemptions = (Method) getDeclaredMethod.invoke(vmRuntimeClass, "setHiddenApiExemptions", new Class[]{String[].class});
//
//            Object vmRuntime = getRuntime.invoke(null);
//            setHiddenApiExemptions.invoke(vmRuntime, (Object) new String[]{"L"});
//            unsealed = true;
//            return true;
//        } catch (Throwable t) {
//            unsealed = false;
//            return false;
//        }
//    }

    public static <T> T get(Object obj, String field) throws Exception {
       // unseal();
        Field arroll = obj.getClass().getDeclaredField(field);
        arroll.setAccessible(true);
        Object value = arroll.get(obj);
        return (T) value;
    }

    public static <T> T getStatic(String className, String field) throws Exception {
      //  unseal();
        Class<?> clazz = Class.forName(className);
        Field arroll = clazz.getDeclaredField(field);
        arroll.setAccessible(true);
        return (T) arroll.get(null);
    }

    public static <T> T invoke(Object obj, String method) throws Exception {
     //   unseal();
        Method arroll = obj.getClass().getDeclaredMethod(method);
        arroll.setAccessible(true);
        return (T) arroll.invoke(obj);
    }

    public static <T> T invokeStatic(String className, String method) throws Exception {
      //  unseal();
        Class<?> clazz = Class.forName(className);
        Method arroll = clazz.getDeclaredMethod(method);
        arroll.setAccessible(true);
        return (T) arroll.invoke(null);
    }

    public static <T> T newInstance(String className) throws Exception {
       // unseal();
        Class<?> clazz = Class.forName(className);
        Constructor<?> constructor = clazz.getDeclaredConstructor();
        constructor.setAccessible(true);
        return (T) constructor.newInstance();
    }

}
