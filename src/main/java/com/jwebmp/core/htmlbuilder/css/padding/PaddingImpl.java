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
package com.jwebmp.core.htmlbuilder.css.padding;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * To shorten the code, it is possible to specify all the margin properties in one property.
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class PaddingImpl extends CSSImplementationAdapter<Padding, PaddingImpl>
        implements CSSImplementationClass<Padding, PaddingImpl> {

    @CSSDetail(cssName = "padding-right", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl paddingRight;

    @CSSDetail(cssName = "padding-right", cssVersion = CSSVersions.CSS21)
    private PaddingSetting paddingRight$;

    @CSSDetail(cssName = "padding-left", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl paddingLeft;

    @CSSDetail(cssName = "padding-left", cssVersion = CSSVersions.CSS21)
    private PaddingSetting paddingLeft$;

    @CSSDetail(cssName = "padding-top", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl paddingTop;

    @CSSDetail(cssName = "padding-top", cssVersion = CSSVersions.CSS21)
    private PaddingSetting paddingTop$;

    @CSSDetail(cssName = "padding-bottom", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl paddingBottom;

    @CSSDetail(cssName = "padding-bottom", cssVersion = CSSVersions.CSS21)
    private PaddingSetting paddingBottom$;

    /**
     * Constructs a new padding object
     */
    public PaddingImpl() {
        // nothing needed
    }

    @Override
    public String toString() {
        String out = "";
        out += paddingTop + StaticStrings.STRING_SPACE;
        out += paddingTop$ + StaticStrings.STRING_SPACE;
        out += paddingRight + StaticStrings.STRING_SPACE;
        out += paddingRight$ + StaticStrings.STRING_SPACE;
        out += paddingBottom + StaticStrings.STRING_SPACE;
        out += paddingBottom$ + StaticStrings.STRING_SPACE;
        out += paddingLeft + StaticStrings.STRING_SPACE;
        out += paddingLeft$ + StaticStrings.STRING_SPACE;
        out = out.replaceAll("null", "");
        out = out.trim();
        return out;
    }

    /**
     * @return the configured measurement for {@code padding-right} used in the shorthand, or {@code null} when
     *     unset
     */
    public MeasurementCSSImpl getPaddingRight() {
        return paddingRight;
    }

    /**
     * @param paddingRight the measurement for {@code padding-right} used in the shorthand to store, or {@code null}
     *     to clear it
     */
    public void setPaddingRight(MeasurementCSSImpl paddingRight) {
        this.paddingRight = paddingRight;
    }

    /**
     * @return the configured keyword for {@code padding-right} used in the shorthand, or {@code null} when unset
     */
    public PaddingSetting getPaddingRight$() {
        return paddingRight$;
    }

    /**
     * @param paddingRight$ the keyword for {@code padding-right} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setPaddingRight$(PaddingSetting paddingRight$) {
        this.paddingRight$ = paddingRight$;
    }

    /**
     * @return the configured measurement for {@code padding-left} used in the shorthand, or {@code null} when unset
     */
    public MeasurementCSSImpl getPaddingLeft() {
        return paddingLeft;
    }

    /**
     * @param paddingLeft the measurement for {@code padding-left} used in the shorthand to store, or {@code null}
     *     to clear it
     */
    public void setPaddingLeft(MeasurementCSSImpl paddingLeft) {
        this.paddingLeft = paddingLeft;
    }

    /**
     * @return the configured keyword for {@code padding-left} used in the shorthand, or {@code null} when unset
     */
    public PaddingSetting getPaddingLeft$() {
        return paddingLeft$;
    }

    /**
     * @param paddingLeft$ the keyword for {@code padding-left} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setPaddingLeft$(PaddingSetting paddingLeft$) {
        this.paddingLeft$ = paddingLeft$;
    }

    /**
     * @return the configured measurement for {@code padding-top} used in the shorthand, or {@code null} when unset
     */
    public MeasurementCSSImpl getPaddingTop() {
        return paddingTop;
    }

    /**
     * @param paddingTop the measurement for {@code padding-top} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setPaddingTop(MeasurementCSSImpl paddingTop) {
        this.paddingTop = paddingTop;
    }

    /**
     * @return the configured keyword for {@code padding-top} used in the shorthand, or {@code null} when unset
     */
    public PaddingSetting getPaddingTop$() {
        return paddingTop$;
    }

    /**
     * @param paddingTop$ the keyword for {@code padding-top} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setPaddingTop$(PaddingSetting paddingTop$) {
        this.paddingTop$ = paddingTop$;
    }

    /**
     * @return the configured measurement for {@code padding-bottom} used in the shorthand, or {@code null} when
     *     unset
     */
    public MeasurementCSSImpl getPaddingBottom() {
        return paddingBottom;
    }

    /**
     * @param paddingBottom the measurement for {@code padding-bottom} used in the shorthand to store, or
     *     {@code null} to clear it
     */
    public void setPaddingBottom(MeasurementCSSImpl paddingBottom) {
        this.paddingBottom = paddingBottom;
    }

    /**
     * @return the configured keyword for {@code padding-bottom} used in the shorthand, or {@code null} when unset
     */
    public PaddingSetting getPaddingBottom$() {
        return paddingBottom$;
    }

    /**
     * @param paddingBottom$ the keyword for {@code padding-bottom} used in the shorthand to store, or {@code null}
     *     to clear it
     */
    public void setPaddingBottom$(PaddingSetting paddingBottom$) {
        this.paddingBottom$ = paddingBottom$;
    }
}
