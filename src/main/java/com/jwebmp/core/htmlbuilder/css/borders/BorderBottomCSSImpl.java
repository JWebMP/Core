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
package com.jwebmp.core.htmlbuilder.css.borders;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSSImpl;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.enumarations.BorderStyles;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * CSS Border Properties
 * <p>
 * The CSS border properties allow you to specify the style, width, and color of an element's border.
 * <p>
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class BorderBottomCSSImpl extends CSSImplementationAdapter<BorderBottomCSS, BorderBottomCSSImpl>
        implements CSSImplementationClass<BorderBottomCSS, BorderBottomCSSImpl> {

    @CSSDetail(cssName = "border-bottom-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderBottomColor;

    @CSSDetail(cssName = "border-bottom-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderBottomColor$;

    @CSSDetail(cssName = "border-bottom-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderBottomStyle;

    @CSSDetail(cssName = "border-bottom-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderBottomWidth;

    /**
     * Default Border Bottom
     */
    public BorderBottomCSSImpl() {
        // Nothing Needed
    }

    @Override
    public String toString() {
        String out = "";
        out += borderBottomWidth + StaticStrings.STRING_SPACE;
        out += borderBottomStyle + StaticStrings.STRING_SPACE;
        out += borderBottomColor + StaticStrings.STRING_SPACE;
        out += borderBottomColor$ + StaticStrings.STRING_SPACE;
        out = out.replaceAll("null", "");
        out = out.trim();
        return out;
    }

    /**
     * @return the configured custom color for {@code border-bottom-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderBottomColor() {
        return borderBottomColor;
    }

    /**
     * @param borderBottomColor the custom color for {@code border-bottom-color} to store, or {@code null} to clear
     *     it
     */
    public void setBorderBottomColor(ColourCSSImpl borderBottomColor) {
        this.borderBottomColor = borderBottomColor;
    }

    /**
     * @return the configured named color for {@code border-bottom-color}, or {@code null} when unset
     */
    public ColourNames getBorderBottomColor$() {
        return borderBottomColor$;
    }

    /**
     * @param borderBottomColor$ the named color for {@code border-bottom-color} to store, or {@code null} to clear
     *     it
     */
    public void setBorderBottomColor$(ColourNames borderBottomColor$) {
        this.borderBottomColor$ = borderBottomColor$;
    }

    /**
     * @return the configured line style for {@code border-bottom-style}, or {@code null} when unset
     */
    public BorderStyles getBorderBottomStyle() {
        return borderBottomStyle;
    }

    /**
     * @param borderBottomStyle the line style for {@code border-bottom-style} to store, or {@code null} to clear it
     */
    public void setBorderBottomStyle(BorderStyles borderBottomStyle) {
        this.borderBottomStyle = borderBottomStyle;
    }

    /**
     * @return the configured measurement for {@code border-bottom-width}, or {@code null} when unset
     */
    public MeasurementCSSImpl getBorderBottomWidth() {
        return borderBottomWidth;
    }

    /**
     * @param borderBottomWidth the measurement for {@code border-bottom-width} to store, or {@code null} to clear
     *     it
     */
    public void setBorderBottomWidth(MeasurementCSSImpl borderBottomWidth) {
        this.borderBottomWidth = borderBottomWidth;
    }
}
