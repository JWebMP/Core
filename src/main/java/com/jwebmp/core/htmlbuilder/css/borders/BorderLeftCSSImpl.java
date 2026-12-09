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
public class BorderLeftCSSImpl extends CSSImplementationAdapter<BorderLeftCSS, BorderLeftCSSImpl>
        implements CSSImplementationClass<BorderLeftCSS, BorderLeftCSSImpl> {

    @CSSDetail(cssName = "border-left-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderLeftColor;

    @CSSDetail(cssName = "border-left-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderLeftColor$;

    @CSSDetail(cssName = "border-left-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderLeftStyle;

    @CSSDetail(cssName = "border-left-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderLeftWidth;

    public BorderLeftCSSImpl() {
        // Nothing needed
    }

    @Override
    public String toString() {
        String out = "";
        out += borderLeftWidth + StaticStrings.STRING_SPACE;
        out += borderLeftStyle + StaticStrings.STRING_SPACE;
        out += borderLeftColor + StaticStrings.STRING_SPACE;
        out += borderLeftColor$ + StaticStrings.STRING_SPACE;
        out = out.replaceAll("null", "");
        out = out.trim();
        return out;
    }

    /**
     * @return the configured custom color for {@code border-left-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderLeftColor() {
        return borderLeftColor;
    }

    /**
     * @param borderLeftColor the custom color for {@code border-left-color} to store, or {@code null} to clear it
     */
    public void setBorderLeftColor(ColourCSSImpl borderLeftColor) {
        this.borderLeftColor = borderLeftColor;
    }

    /**
     * @return the configured named color for {@code border-left-color}, or {@code null} when unset
     */
    public ColourNames getBorderLeftColor$() {
        return borderLeftColor$;
    }

    /**
     * @param borderLeftColor$ the named color for {@code border-left-color} to store, or {@code null} to clear it
     */
    public void setBorderLeftColor$(ColourNames borderLeftColor$) {
        this.borderLeftColor$ = borderLeftColor$;
    }

    /**
     * @return the configured line style for {@code border-left-style}, or {@code null} when unset
     */
    public BorderStyles getBorderLeftStyle() {
        return borderLeftStyle;
    }

    /**
     * @param borderLeftStyle the line style for {@code border-left-style} to store, or {@code null} to clear it
     */
    public void setBorderLeftStyle(BorderStyles borderLeftStyle) {
        this.borderLeftStyle = borderLeftStyle;
    }

    /**
     * @return the configured measurement for {@code border-left-width}, or {@code null} when unset
     */
    public MeasurementCSSImpl getBorderLeftWidth() {
        return borderLeftWidth;
    }

    /**
     * @param borderLeftWidth the measurement for {@code border-left-width} to store, or {@code null} to clear it
     */
    public void setBorderLeftWidth(MeasurementCSSImpl borderLeftWidth) {
        this.borderLeftWidth = borderLeftWidth;
    }
}
