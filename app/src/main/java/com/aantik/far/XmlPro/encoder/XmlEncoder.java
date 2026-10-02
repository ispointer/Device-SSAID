package com.aantik.far.XmlPro.encoder;

/*
 * Created by aantik
 * 10/2/2026 12:10 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public interface XmlEncoder<T> {
    byte[] encode(T document) throws Exception;
}