package com.aantik.far.XmlPro.decoder;

/*
 * Created by aantik
 * 10/2/2026 04:32 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public interface XmlDecoder<T> {
    T decode(byte[] rawData) throws Exception;
}