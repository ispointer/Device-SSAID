package com.aantik.far.XmlPro;

import com.aantik.far.XmlPro.decoder.SsaidXmlDecoder;
import com.aantik.far.XmlPro.decoder.XmlDecoder;
import com.aantik.far.XmlPro.encoder.SsaidXmlEncoder;
import com.aantik.far.XmlPro.encoder.XmlEncoder;
import com.aantik.far.XmlPro.model.SettingsDoc;

/*
 * Created by aantik
 * 10/2/2026 7:01 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */

public class XmlProcessor<T> {

    private final XmlDecoder<T> decoder;
    private final XmlEncoder<T> encoder;

    public XmlProcessor(XmlDecoder<T> decoder, XmlEncoder<T> encoder) {
        this.decoder = decoder;
        this.encoder = encoder;
    }

    public static XmlProcessor<SettingsDoc> forSsaid() {
        return new XmlProcessor<>(SsaidXmlDecoder.getInstance(), SsaidXmlEncoder.getInstance());
    }

    public T decode(byte[] rawData) throws Exception {
        return decoder.decode(rawData);
    }

    public byte[] encode(T document) throws Exception {
        return encoder.encode(document);
    }
}