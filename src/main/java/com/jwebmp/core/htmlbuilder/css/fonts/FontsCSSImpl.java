/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.jwebmp.core.htmlbuilder.css.fonts;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

/**
 * The CSS font properties define the font family, boldness, size, and the style of a text.
 * <p>
 * see http://www.w3schools.com/css/css_font.asp
 *
 * @author GedMarc
 */
public class FontsCSSImpl extends CSSImplementationAdapter<FontsCSS, FontsCSSImpl>
        implements CSSImplementationClass<FontsCSS, FontsCSSImpl> {

    @CSSDetail(cssName = "font-family", cssVersion = CSSVersions.CSS21)
    private FontFamilies fontFamily;

    @CSSDetail(cssName = "font-size", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl fontSize;

    @CSSDetail(cssName = "font-style", cssVersion = CSSVersions.CSS21)
    private FontStyles fontStyle;

    @CSSDetail(cssName = "font-variant", cssVersion = CSSVersions.CSS21)
    private FontVariants fontVariant;

    @CSSDetail(cssName = "font-weight", cssVersion = CSSVersions.CSS21)
    private FontWeights fontWeight;

    @CSSDetail(cssName = "font-weight", cssVersion = CSSVersions.CSS21)
    private Integer fontWeight$;

    /**
     * @return the configured font family, or {@code null} when unset
     */
    public FontFamilies getFontFamily() {
        return fontFamily;
    }

    /**
     * @param fontFamily the font family to store, or {@code null} to clear it
     */
    public void setFontFamily(FontFamilies fontFamily) {
        this.fontFamily = fontFamily;
    }

    /**
     * @return the configured font-size measurement, or {@code null} when unset
     */
    public MeasurementCSSImpl getFontSize() {
        return fontSize;
    }

    /**
     * @param fontSize the font-size measurement to store, or {@code null} to clear it
     */
    public void setFontSize(MeasurementCSSImpl fontSize) {
        this.fontSize = fontSize;
    }

    /**
     * @return the configured font style, or {@code null} when unset
     */
    public FontStyles getFontStyle() {
        return fontStyle;
    }

    /**
     * @param fontStyle the font style to store, or {@code null} to clear it
     */
    public void setFontStyle(FontStyles fontStyle) {
        this.fontStyle = fontStyle;
    }

    /**
     * @return the configured font variant, or {@code null} when unset
     */
    public FontVariants getFontVariant() {
        return fontVariant;
    }

    /**
     * @param fontVariant the font variant to store, or {@code null} to clear it
     */
    public void setFontVariant(FontVariants fontVariant) {
        this.fontVariant = fontVariant;
    }

    /**
     * @return the configured font-weight keyword, or {@code null} when unset
     */
    public FontWeights getFontWeight() {
        return fontWeight;
    }

    /**
     * @param fontWeight the font-weight keyword to store, or {@code null} to clear it
     */
    public void setFontWeight(FontWeights fontWeight) {
        this.fontWeight = fontWeight;
    }

    /**
     * @return the configured numeric font weight, or {@code null} when unset
     */
    public int getFontWeight$() {
        return fontWeight$;
    }

    /**
     * @param fontWeight$ the numeric font weight to store, or {@code null} to clear it
     */
    public void setFontWeight$(Integer fontWeight$) {
        this.fontWeight$ = fontWeight$;
    }
}
