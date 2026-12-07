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
package com.jwebmp.core.htmlbuilder.css.displays;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

/**
 * The display property is the most important CSS property for controlling layout.
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class DisplayCSSImpl extends CSSImplementationAdapter<DisplayCSS, DisplayCSSImpl>
        implements CSSImplementationClass<DisplayCSS, DisplayCSSImpl> {
    @CSSDetail(cssName = "display", cssVersion = CSSVersions.CSS21)
    private Displays display;

    @CSSDetail(cssName = "cursor", cssVersion = CSSVersions.CSS21)
    private Cursors oursor;

    @CSSDetail(cssName = "overflow", cssVersion = CSSVersions.CSS21)
    private Overflows overflow;

    @CSSDetail(cssName = "overflow-x", cssVersion = CSSVersions.CSS21)
    private Overflows overflowX;

    @CSSDetail(cssName = "overflow-y", cssVersion = CSSVersions.CSS21)
    private Overflows overflowY;

    @CSSDetail(cssName = "position", cssVersion = CSSVersions.CSS21)
    private Positions position;

    @CSSDetail(cssName = "float", cssVersion = CSSVersions.CSS21)
    private Floats floatProperty;

    @CSSDetail(cssName = "z-index", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl zIndex;

    @CSSDetail(cssName = "bottom", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl bottom;

    @CSSDetail(cssName = "left", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl left;

    @CSSDetail(cssName = "displayright", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl right;

    @CSSDetail(cssName = "top", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl top;

    /**
     * New instance of the Impl
     */
    public DisplayCSSImpl() {
        // Nothing Needed
    }

    /**
     * @return the configured layout mode for {@code display}, or {@code null} when unset
     */
    public Displays getDisplay() {
        return display;
    }

    /**
     * @param display the layout mode for {@code display} to store, or {@code null} to clear it
     */
    public void setDisplay(Displays display) {
        this.display = display;
    }

    /**
     * @return the configured pointer appearance for {@code cursor}, or {@code null} when unset
     */
    public Cursors getCursor() {
        return oursor;
    }

    /**
     * @return the configured overflow policy for both axes, or {@code null} when unset
     */
    public Overflows getOverflow() {
        return overflow;
    }

    /**
     * @param overflow the overflow policy for both axes to store, or {@code null} to clear it
     */
    public void setOverflow(Overflows overflow) {
        this.overflow = overflow;
    }

    /**
     * @return the configured horizontal overflow policy, or {@code null} when unset
     */
    public Overflows getOverflowX() {
        return overflowX;
    }

    /**
     * @param overflowX the horizontal overflow policy to store, or {@code null} to clear it
     */
    public void setOverflowX(Overflows overflowX) {
        this.overflowX = overflowX;
    }

    /**
     * @return the configured vertical overflow policy, or {@code null} when unset
     */
    public Overflows getOverflowY() {
        return overflowY;
    }

    /**
     * @param overflowY the vertical overflow policy to store, or {@code null} to clear it
     */
    public void setOverflowY(Overflows overflowY) {
        this.overflowY = overflowY;
    }

    /**
     * @return the configured positioning scheme for {@code position}, or {@code null} when unset
     */
    public Positions getPosition() {
        return position;
    }

    /**
     * @param position the positioning scheme for {@code position} to store, or {@code null} to clear it
     */
    public void setPosition(Positions position) {
        this.position = position;
    }

    /**
     * @return the configured placement for {@code float}, or {@code null} when unset
     */
    public Floats getFloat() {
        return floatProperty;
    }

    /**
     * @param floatProperty the placement for {@code float} to store, or {@code null} to clear it
     */
    public void setFloat(Floats floatProperty) {
        this.floatProperty = floatProperty;
    }

    /**
     * @return the configured stacking value stored for {@code z-index}, or {@code null} when unset
     */
    public MeasurementCSSImpl getZIndex() {
        return zIndex;
    }

    /**
     * @return the configured inset measurement for {@code bottom}, or {@code null} when unset
     */
    public MeasurementCSSImpl getBottom() {
        return bottom;
    }

    /**
     * @param bottom the inset measurement for {@code bottom} to store, or {@code null} to clear it
     */
    public void setBottom(MeasurementCSSImpl bottom) {
        this.bottom = bottom;
    }

    /**
     * @return the configured inset measurement for {@code left}, or {@code null} when unset
     */
    public MeasurementCSSImpl getLeft() {
        return left;
    }

    /**
     * @param left the inset measurement for {@code left} to store, or {@code null} to clear it
     */
    public void setLeft(MeasurementCSSImpl left) {
        this.left = left;
    }

    /**
     * @return the configured inset measurement for {@code right}, or {@code null} when unset
     */
    public MeasurementCSSImpl getRight() {
        return right;
    }

    /**
     * @param right the inset measurement for {@code right} to store, or {@code null} to clear it
     */
    public void setRight(MeasurementCSSImpl right) {
        this.right = right;
    }

    /**
     * @return the configured inset measurement for {@code top}, or {@code null} when unset
     */
    public MeasurementCSSImpl getTop() {
        return top;
    }

    /**
     * @param top the inset measurement for {@code top} to store, or {@code null} to clear it
     */
    public void setTop(MeasurementCSSImpl top) {
        this.top = top;
    }

    /**
     * @param oursor the pointer appearance for {@code cursor} to store, or {@code null} to clear it
     */
    public void setCursor(Cursors oursor) {
        this.oursor = oursor;
    }

    /**
     * Sets the z index
     *
     * @param zIndex
     */
    public void setzIndex(MeasurementCSSImpl zIndex) {
        this.zIndex = zIndex;
    }
}
