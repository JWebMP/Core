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
package com.jwebmp.core.htmlbuilder.css.heightwidth;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementTypes;

/**
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class HeightWidthCSSImpl extends CSSImplementationAdapter<HeightWidthCSS, HeightWidthCSSImpl>
        implements CSSImplementationClass<HeightWidthCSS, HeightWidthCSSImpl> {

    @CSSDetail(cssName = "height", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl height;

    @CSSDetail(cssName = "height", cssVersion = CSSVersions.CSS21)
    private HeightSetting height$;

    @CSSDetail(cssName = "width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl width;

    @CSSDetail(cssName = "width", cssVersion = CSSVersions.CSS21)
    private WidthSetting width$;

    @CSSDetail(cssName = "min-height", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl minHeight;

    @CSSDetail(cssName = "max-height", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl maxHeight;

    @CSSDetail(cssName = "min-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl minWidth;

    @CSSDetail(cssName = "max-width", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl maxWidth;

    /**
     * Constructs a new Height and Width Setting
     */
    public HeightWidthCSSImpl() {
        // No configuration needed
    }

    /**
     * @return the configured measurement for {@code height}, or {@code null} when unset
     */
    public MeasurementCSSImpl getHeight() {
        return height;
    }

    /**
     * @param Height the measurement for {@code height}, or {@code null} to clear this value
     */
    public void setHeight(MeasurementCSSImpl Height) {
        height = Height;
    }

    /**
     * @param Width the {@code height} measurement in CSS pixels
     */
    public void setHeight(int Width) {
        setHeight(Width, MeasurementTypes.Pixels);
    }

    /**
     * @param Width the numeric value for {@code height}
     * @param measurementType the unit of the measurement
     */
    public void setHeight(int Width, MeasurementTypes measurementType) {
        setHeight(new MeasurementCSSImpl(Width, measurementType));
    }

    /**
     * @return the configured keyword for {@code height}, or {@code null} when unset
     */
    public HeightSetting getHeight$() {
        return height$;
    }

    /**
     * @param Height$ the keyword for {@code height}, or {@code null} to clear this value
     */
    public void setHeight$(HeightSetting Height$) {
        height$ = Height$;
    }

    /**
     * @return the configured measurement for {@code width}, or {@code null} when unset
     */
    public MeasurementCSSImpl getWidth() {
        return width;
    }

    /**
     * @param Width the measurement for {@code width}, or {@code null} to clear this value
     */
    public void setWidth(MeasurementCSSImpl Width) {
        width = Width;
    }

    /**
     * @param Width the {@code width} measurement in CSS pixels
     */
    public void setWidth(int Width) {
        setWidth(Width, MeasurementTypes.Pixels);
    }

    /**
     * @param Width the numeric value for {@code width}
     * @param measurementType the unit of the measurement
     */
    public void setWidth(int Width, MeasurementTypes measurementType) {
        setWidth(new MeasurementCSSImpl(Width, measurementType));
    }

    /**
     * @return the configured keyword for {@code width}, or {@code null} when unset
     */
    public WidthSetting getWidth$() {
        return width$;
    }

    /**
     * @param Width$ the keyword for {@code width}, or {@code null} to clear this value
     */
    public void setWidth$(WidthSetting Width$) {
        width$ = Width$;
    }

    /**
     * @return the configured measurement for {@code min-height}, or {@code null} when unset
     */
    public MeasurementCSSImpl getMinHeight() {
        return minHeight;
    }

    /**
     * @param minHeight the measurement for {@code min-height}, or {@code null} to clear this value
     */
    public void setMinHeight(MeasurementCSSImpl minHeight) {
        this.minHeight = minHeight;
    }

    /**
     * @param Width the {@code min-height} measurement in CSS pixels
     */
    public void setMinHeight(int Width) {
        setMinHeight(Width, MeasurementTypes.Pixels);
    }

    /**
     * @param Width the numeric value for {@code min-height}
     * @param measurementType the unit of the measurement
     */
    public void setMinHeight(int Width, MeasurementTypes measurementType) {
        setMinHeight(new MeasurementCSSImpl(Width, measurementType));
    }

    /**
     * @return the configured measurement for {@code max-height}, or {@code null} when unset
     */
    public MeasurementCSSImpl getMaxHeight() {
        return maxHeight;
    }

    /**
     * @param maxHeight the measurement for {@code max-height}, or {@code null} to clear this value
     */
    public void setMaxHeight(MeasurementCSSImpl maxHeight) {
        this.maxHeight = maxHeight;
    }

    /**
     * @param Width the {@code max-height} measurement in CSS pixels
     */
    public void setMaxHeight(int Width) {
        setMaxHeight(Width, MeasurementTypes.Pixels);
    }

    /**
     * @param Width the numeric value for {@code max-height}
     * @param measurementType the unit of the measurement
     */
    public void setMaxHeight(int Width, MeasurementTypes measurementType) {
        setMaxHeight(new MeasurementCSSImpl(Width, measurementType));
    }

    /**
     * @return the configured measurement for {@code min-width}, or {@code null} when unset
     */
    public MeasurementCSSImpl getMinWidth() {
        return minWidth;
    }

    /**
     * @param minWidth the measurement for {@code min-width}, or {@code null} to clear this value
     */
    public void setMinWidth(MeasurementCSSImpl minWidth) {
        this.minWidth = minWidth;
    }

    /**
     * @param Width the {@code min-width} measurement in CSS pixels
     */
    public void setMinWidth(int Width) {
        setMinWidth(Width, MeasurementTypes.Pixels);
    }

    /**
     * @param Width the numeric value for {@code min-width}
     * @param measurementType the unit of the measurement
     */
    public void setMinWidth(int Width, MeasurementTypes measurementType) {
        setMinWidth(new MeasurementCSSImpl(Width, measurementType));
    }

    /**
     * @return the configured measurement for {@code max-width}, or {@code null} when unset
     */
    public MeasurementCSSImpl getMaxWidth() {
        return maxWidth;
    }

    /**
     * @param maxWidth the measurement for {@code max-width}, or {@code null} to clear this value
     */
    public void setMaxWidth(MeasurementCSSImpl maxWidth) {
        this.maxWidth = maxWidth;
    }

    /**
     * @param Width the {@code max-width} measurement in CSS pixels
     */
    public void setMaxWidth(int Width) {
        setMaxWidth(Width, MeasurementTypes.Pixels);
    }

    /**
     * @param Width the numeric value for {@code max-width}
     * @param measurementType the unit of the measurement
     */
    public void setMaxWidth(int Width, MeasurementTypes measurementType) {
        setMaxWidth(new MeasurementCSSImpl(Width, measurementType));
    }
}
