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
