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
