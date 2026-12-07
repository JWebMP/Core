/*
 * Copyright (C) 2016 GedMarc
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
package com.jwebmp.core.htmlbuilder.css.outline;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSSImpl;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.enumarations.BorderStyles;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

/**
 * An outline is a line drawn around an element - outside the border. This can be use to make an element "stand out".
 * <p>
 * The CSS outline properties specify the style, color, and width of an outline.
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class OutlineCSSImpl extends CSSImplementationAdapter<OutlineCSS, OutlineCSSImpl>
        implements CSSImplementationClass<OutlineCSS, OutlineCSSImpl> {

    @CSSDetail(cssName = "outline-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl outlineColor;

    @CSSDetail(cssName = "outline-color", cssVersion = CSSVersions.CSS21)
    private ColourNames outlineColor$;

    @CSSDetail(cssName = "outline-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles outlineStyle;

    @CSSDetail(cssName = "outline-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl outlineWidth;

    @CSSDetail(cssName = "outline-offset", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl outlineOffset;

    /**
     * Outline of the CSS
     */
    public OutlineCSSImpl() {
        // Nothing Needed
    }

    /**
     * @return the configured custom outline color, or {@code null} when unset
     */
    public ColourCSSImpl getOutlineColor() {
        return outlineColor;
    }

    /**
     * @param outlineColor the custom outline color to store, or {@code null} to clear it
     */
    public void setOutlineColor(ColourCSSImpl outlineColor) {
        this.outlineColor = outlineColor;
    }

    /**
     * @return the configured named outline color, or {@code null} when unset
     */
    public ColourNames getOutlineColor$() {
        return outlineColor$;
    }

    /**
     * @param outlineColor$ the named outline color to store, or {@code null} to clear it
     */
    public void setOutlineColor$(ColourNames outlineColor$) {
        this.outlineColor$ = outlineColor$;
    }

    /**
     * @return the configured outline line style, or {@code null} when unset
     */
    public BorderStyles getOutlineStyle() {
        return outlineStyle;
    }

    /**
     * @param outlineStyle the outline line style to store, or {@code null} to clear it
     */
    public void setOutlineStyle(BorderStyles outlineStyle) {
        this.outlineStyle = outlineStyle;
    }

    /**
     * @return the configured outline width measurement, or {@code null} when unset
     */
    public MeasurementCSSImpl getOutlineWidth() {
        return outlineWidth;
    }

    /**
     * @param outlineWidth the outline width measurement to store, or {@code null} to clear it
     */
    public void setOutlineWidth(MeasurementCSSImpl outlineWidth) {
        this.outlineWidth = outlineWidth;
    }

    /**
     * @return the configured spacing between the border and outline, or {@code null} when unset
     */
    public MeasurementCSSImpl getOutlineOffset() {
        return outlineOffset;
    }

    /**
     * @param outlineOffset the spacing between the border and outline to store, or {@code null} to clear it
     */
    public void setOutlineOffset(MeasurementCSSImpl outlineOffset) {
        this.outlineOffset = outlineOffset;
    }
}
