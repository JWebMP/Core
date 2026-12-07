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
