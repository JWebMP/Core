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
public class BorderRightCSSImpl extends CSSImplementationAdapter<BorderRightCSS, BorderRightCSSImpl>
        implements CSSImplementationClass<BorderRightCSS, BorderRightCSSImpl> {

    @CSSDetail(cssName = "border-right-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderRightColor;

    @CSSDetail(cssName = "border-right-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderRightColor$;

    @CSSDetail(cssName = "border-right-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderRightStyle;

    @CSSDetail(cssName = "border-right-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderRightWidth;

    public BorderRightCSSImpl() {
        // Nothing Needed
    }

    @Override
    public String toString() {
        String out = "";
        out += borderRightWidth + StaticStrings.STRING_SPACE;
        out += borderRightStyle + StaticStrings.STRING_SPACE;
        out += borderRightColor + StaticStrings.STRING_SPACE;
        out += borderRightColor$ + StaticStrings.STRING_SPACE;
        out = out.replaceAll("null", "");
        out = out.trim();
        return out;
    }

    /**
     * @return the configured custom color for {@code border-right-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderRightColor() {
        return borderRightColor;
    }

    /**
     * @param borderRightColor the custom color for {@code border-right-color} to store, or {@code null} to clear it
     */
    public void setBorderRightColor(ColourCSSImpl borderRightColor) {
        this.borderRightColor = borderRightColor;
    }

    /**
     * @return the configured named color for {@code border-right-color}, or {@code null} when unset
     */
    public ColourNames getBorderRightColor$() {
        return borderRightColor$;
    }

    /**
     * @param borderRightColor$ the named color for {@code border-right-color} to store, or {@code null} to clear it
     */
    public void setBorderRightColor$(ColourNames borderRightColor$) {
        this.borderRightColor$ = borderRightColor$;
    }

    /**
     * @return the configured line style for {@code border-right-style}, or {@code null} when unset
     */
    public BorderStyles getBorderRightStyle() {
        return borderRightStyle;
    }

    /**
     * @param borderRightStyle the line style for {@code border-right-style} to store, or {@code null} to clear it
     */
    public void setBorderRightStyle(BorderStyles borderRightStyle) {
        this.borderRightStyle = borderRightStyle;
    }

    /**
     * @return the configured measurement for {@code border-right-width}, or {@code null} when unset
     */
    public MeasurementCSSImpl getBorderRightWidth() {
        return borderRightWidth;
    }

    /**
     * @param borderRightWidth the measurement for {@code border-right-width} to store, or {@code null} to clear it
     */
    public void setBorderRightWidth(MeasurementCSSImpl borderRightWidth) {
        this.borderRightWidth = borderRightWidth;
    }
}
