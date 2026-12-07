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

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * CSS getBorder Properties
 * <p>
 * The CSS border properties allow you to specify the style, width, and color of an element's border.
 * <p>
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
@Getter
@Setter
@Accessors(chain = false, fluent = false)
public class BorderCSSImpl extends CSSImplementationAdapter<BorderCSS, BorderCSSImpl>
        implements CSSImplementationClass<BorderCSS, BorderCSSImpl> {

    /**
     * @return the configured custom color for {@code border-bottom-color}, or {@code null} when unset
     * @param borderBottomColor the custom color for {@code border-bottom-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-bottom-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderBottomColor;

    /**
     * @return the configured named color for {@code border-bottom-color}, or {@code null} when unset
     * @param borderBottomColor$ the named color for {@code border-bottom-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-bottom-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderBottomColor$;

    /**
     * @return the configured line style for {@code border-bottom-style}, or {@code null} when unset
     * @param borderBottomStyle the line style for {@code border-bottom-style}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-bottom-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderBottomStyle;

    /**
     * @return the configured measurement for {@code border-bottom-width}, or {@code null} when unset
     * @param borderBottomWidth the measurement for {@code border-bottom-width}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-bottom-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderBottomWidth;

    /**
     * @return the configured custom color for {@code border-left-color}, or {@code null} when unset
     * @param borderLeftColor the custom color for {@code border-left-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-left-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderLeftColor;

    /**
     * @return the configured named color for {@code border-left-color}, or {@code null} when unset
     * @param borderLeftColor$ the named color for {@code border-left-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-left-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderLeftColor$;

    /**
     * @return the configured line style for {@code border-left-style}, or {@code null} when unset
     * @param borderLeftStyle the line style for {@code border-left-style}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-left-Style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderLeftStyle;

    /**
     * @return the configured measurement for {@code border-left-width}, or {@code null} when unset
     * @param borderLeftWidth the measurement for {@code border-left-width}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-left-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderLeftWidth;

    /**
     * @return the configured custom color for {@code border-right-color}, or {@code null} when unset
     * @param borderRightColor the custom color for {@code border-right-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-right-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderRightColor;

    /**
     * @return the configured named color for {@code border-right-color}, or {@code null} when unset
     * @param borderRightColor$ the named color for {@code border-right-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-right-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderRightColor$;

    /**
     * @return the configured line style for {@code border-right-style}, or {@code null} when unset
     * @param borderRightStyle the line style for {@code border-right-style}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-right-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderRightStyle;

    /**
     * @return the configured measurement for {@code border-right-width}, or {@code null} when unset
     * @param borderRightWidth the measurement for {@code border-right-width}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-right-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderRightWidth;

    /**
     * @return the configured custom color for {@code border-top-color}, or {@code null} when unset
     * @param borderTopColor the custom color for {@code border-top-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-top-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderTopColor;

    /**
     * @return the configured named color for {@code border-top-color}, or {@code null} when unset
     * @param borderTopColor$ the named color for {@code border-top-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-top-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderTopColor$;

    /**
     * @return the configured line style for {@code border-top-style}, or {@code null} when unset
     * @param borderTopStyle the line style for {@code border-top-style}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-top-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderTopStyle;

    /**
     * @return the configured measurement for {@code border-top-width}, or {@code null} when unset
     * @param borderTopWidth the measurement for {@code border-top-width}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-top-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderTopWidth;

    /**
     * @return the configured {@code border} shorthand, or {@code null} when unset
     * @param border the {@code border} shorthand, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border", cssVersion = CSSVersions.CSS21)
    private BorderImpl border;

    /**
     * @return the configured {@code border-bottom} shorthand, or {@code null} when unset
     * @param borderBottom the {@code border-bottom} shorthand, or {@code null} to clear this value
     */
    private BorderBottomCSSImpl borderBottom;

    /**
     * @return the configured {@code border-left} shorthand, or {@code null} when unset
     * @param borderLeft the {@code border-left} shorthand, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-left", cssVersion = CSSVersions.CSS21)
    private BorderBottomCSSImpl borderLeft;

    /**
     * @return the configured {@code border-right} shorthand, or {@code null} when unset
     * @param borderRight the {@code border-right} shorthand, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-right", cssVersion = CSSVersions.CSS21)
    private BorderBottomCSSImpl borderRight;

    /**
     * @return the configured {@code border-top} shorthand, or {@code null} when unset
     * @param borderTop the {@code border-top} shorthand, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "border-top", cssVersion = CSSVersions.CSS21)
    private BorderBottomCSSImpl borderTop;

    /**
     * A default border
     */
    public BorderCSSImpl() {
        // Nothing needed to be done
    }

}
