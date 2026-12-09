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
public class BorderTopCSSImpl extends CSSImplementationAdapter<BorderTopCSS, BorderTopCSSImpl>
        implements CSSImplementationClass<BorderTopCSS, BorderTopCSSImpl> {

    @CSSDetail(cssName = "border-top-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderTopColor;

    @CSSDetail(cssName = "border-top-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderTopColor$;

    @CSSDetail(cssName = "border-top-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderTopStyle;

    @CSSDetail(cssName = "border-top-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderTopWidth;

    public BorderTopCSSImpl() {
        // Nothing Needed
    }

    @Override
    public String toString() {
        String out = "";
        out += borderTopWidth + StaticStrings.STRING_SPACE;
        out += borderTopStyle + StaticStrings.STRING_SPACE;
        out += borderTopColor + StaticStrings.STRING_SPACE;
        out += borderTopColor$ + StaticStrings.STRING_SPACE;
        out = out.replaceAll("null", "");
        out = out.trim();
        return out;
    }

    /**
     * @return the configured custom color for {@code border-top-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderTopColor() {
        return borderTopColor;
    }

    /**
     * @param borderTopColor the custom color for {@code border-top-color} to store, or {@code null} to clear it
     */
    public void setBorderTopColor(ColourCSSImpl borderTopColor) {
        this.borderTopColor = borderTopColor;
    }

    /**
     * @return the configured named color for {@code border-top-color}, or {@code null} when unset
     */
    public ColourNames getBorderTopColor$() {
        return borderTopColor$;
    }

    /**
     * @param borderTopColor$ the named color for {@code border-top-color} to store, or {@code null} to clear it
     */
    public void setBorderTopColor$(ColourNames borderTopColor$) {
        this.borderTopColor$ = borderTopColor$;
    }

    /**
     * @return the configured line style for {@code border-top-style}, or {@code null} when unset
     */
    public BorderStyles getBorderTopStyle() {
        return borderTopStyle;
    }

    /**
     * @param borderTopStyle the line style for {@code border-top-style} to store, or {@code null} to clear it
     */
    public void setBorderTopStyle(BorderStyles borderTopStyle) {
        this.borderTopStyle = borderTopStyle;
    }

    /**
     * @return the configured measurement for {@code border-top-width}, or {@code null} when unset
     */
    public MeasurementCSSImpl getBorderTopWidth() {
        return borderTopWidth;
    }

    /**
     * @param borderTopWidth the measurement for {@code border-top-width} to store, or {@code null} to clear it
     */
    public void setBorderTopWidth(MeasurementCSSImpl borderTopWidth) {
        this.borderTopWidth = borderTopWidth;
    }
}
