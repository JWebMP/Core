/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
