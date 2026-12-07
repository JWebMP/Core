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

/**
 * CSS getBorder Properties
 * <p>
 * The CSS border properties allow you to specify the style, width, and color of an element's border.
 * <p>
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class BorderCSSImpl extends CSSImplementationAdapter<BorderCSS, BorderCSSImpl>
        implements CSSImplementationClass<BorderCSS, BorderCSSImpl> {

    @CSSDetail(cssName = "border-bottom-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderBottomColor;

    @CSSDetail(cssName = "border-bottom-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderBottomColor$;

    @CSSDetail(cssName = "border-bottom-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderBottomStyle;

    @CSSDetail(cssName = "border-bottom-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderBottomWidth;

    @CSSDetail(cssName = "border-left-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderLeftColor;

    @CSSDetail(cssName = "border-left-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderLeftColor$;

    @CSSDetail(cssName = "border-left-Style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderLeftStyle;

    @CSSDetail(cssName = "border-left-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderLeftWidth;

    @CSSDetail(cssName = "border-right-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderRightColor;

    @CSSDetail(cssName = "border-right-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderRightColor$;

    @CSSDetail(cssName = "border-right-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderRightStyle;

    @CSSDetail(cssName = "border-right-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderRightWidth;

    @CSSDetail(cssName = "border-top-color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl borderTopColor;

    @CSSDetail(cssName = "border-top-color", cssVersion = CSSVersions.CSS21)
    private ColourNames borderTopColor$;

    @CSSDetail(cssName = "border-top-style", cssVersion = CSSVersions.CSS21)
    private BorderStyles borderTopStyle;

    @CSSDetail(cssName = "border-top-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderTopWidth;

    @CSSDetail(cssName = "border", cssVersion = CSSVersions.CSS21)
    private BorderImpl border;

    private BorderBottomCSSImpl borderBottom;

    @CSSDetail(cssName = "border-left", cssVersion = CSSVersions.CSS21)
    private BorderBottomCSSImpl borderLeft;

    @CSSDetail(cssName = "border-right", cssVersion = CSSVersions.CSS21)
    private BorderBottomCSSImpl borderRight;

    @CSSDetail(cssName = "border-top", cssVersion = CSSVersions.CSS21)
    private BorderBottomCSSImpl borderTop;

    /**
     * A default border
     */
    public BorderCSSImpl() {
        // Nothing needed to be done
    }

    /**
     * @return the configured custom color for {@code border-bottom-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderBottomColor() {
        return borderBottomColor;
    }

    /**
     * @param borderBottomColor the custom color for {@code border-bottom-color}, or {@code null} to clear this
     *     value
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
     * @param borderBottomColor$ the named color for {@code border-bottom-color}, or {@code null} to clear this
     *     value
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
     * @param borderBottomStyle the line style for {@code border-bottom-style}, or {@code null} to clear this value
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
     * @param borderBottomWidth the measurement for {@code border-bottom-width}, or {@code null} to clear this
     *     value
     */
    public void setBorderBottomWidth(MeasurementCSSImpl borderBottomWidth) {
        this.borderBottomWidth = borderBottomWidth;
    }

    /**
     * @return the configured custom color for {@code border-left-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderLeftColor() {
        return borderLeftColor;
    }

    /**
     * @param borderLeftColor the custom color for {@code border-left-color}, or {@code null} to clear this value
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
     * @param borderLeftColor$ the named color for {@code border-left-color}, or {@code null} to clear this value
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
     * @param borderLeftStyle the line style for {@code border-left-style}, or {@code null} to clear this value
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
     * @param borderLeftWidth the measurement for {@code border-left-width}, or {@code null} to clear this value
     */
    public void setBorderLeftWidth(MeasurementCSSImpl borderLeftWidth) {
        this.borderLeftWidth = borderLeftWidth;
    }

    /**
     * @return the configured custom color for {@code border-right-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderRightColor() {
        return borderRightColor;
    }

    /**
     * @param borderRightColor the custom color for {@code border-right-color}, or {@code null} to clear this value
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
     * @param borderRightColor$ the named color for {@code border-right-color}, or {@code null} to clear this value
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
     * @param borderRightStyle the line style for {@code border-right-style}, or {@code null} to clear this value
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
     * @param borderRightWidth the measurement for {@code border-right-width}, or {@code null} to clear this value
     */
    public void setBorderRightWidth(MeasurementCSSImpl borderRightWidth) {
        this.borderRightWidth = borderRightWidth;
    }

    /**
     * @return the configured custom color for {@code border-top-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBorderTopColor() {
        return borderTopColor;
    }

    /**
     * @param borderTopColor the custom color for {@code border-top-color}, or {@code null} to clear this value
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
     * @param borderTopColor$ the named color for {@code border-top-color}, or {@code null} to clear this value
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
     * @param borderTopStyle the line style for {@code border-top-style}, or {@code null} to clear this value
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
     * @param borderTopWidth the measurement for {@code border-top-width}, or {@code null} to clear this value
     */
    public void setBorderTopWidth(MeasurementCSSImpl borderTopWidth) {
        this.borderTopWidth = borderTopWidth;
    }

    /**
     * @return the configured {@code border} shorthand, or {@code null} when unset
     */
    public BorderImpl getBorder() {
        return border;
    }

    /**
     * @param border the {@code border} shorthand, or {@code null} to clear this value
     */
    public void setBorder(BorderImpl border) {
        this.border = border;
    }

    /**
     * @return the configured {@code border-bottom} shorthand, or {@code null} when unset
     */
    public BorderBottomCSSImpl getBorderBottom() {
        return borderBottom;
    }

    /**
     * @param borderBottom the {@code border-bottom} shorthand, or {@code null} to clear this value
     */
    public void setBorderBottom(BorderBottomCSSImpl borderBottom) {
        this.borderBottom = borderBottom;
    }

    /**
     * @return the configured {@code border-left} shorthand, or {@code null} when unset
     */
    public BorderBottomCSSImpl getBorderLeft() {
        return borderLeft;
    }

    /**
     * @param borderLeft the {@code border-left} shorthand, or {@code null} to clear this value
     */
    public void setBorderLeft(BorderBottomCSSImpl borderLeft) {
        this.borderLeft = borderLeft;
    }

    /**
     * @return the configured {@code border-right} shorthand, or {@code null} when unset
     */
    public BorderBottomCSSImpl getBorderRight() {
        return borderRight;
    }

    /**
     * @param borderRight the {@code border-right} shorthand, or {@code null} to clear this value
     */
    public void setBorderRight(BorderBottomCSSImpl borderRight) {
        this.borderRight = borderRight;
    }

    /**
     * @return the configured {@code border-top} shorthand, or {@code null} when unset
     */
    public BorderBottomCSSImpl getBorderTop() {
        return borderTop;
    }

    /**
     * @param borderTop the {@code border-top} shorthand, or {@code null} to clear this value
     */
    public void setBorderTop(BorderBottomCSSImpl borderTop) {
        this.borderTop = borderTop;
    }
}
