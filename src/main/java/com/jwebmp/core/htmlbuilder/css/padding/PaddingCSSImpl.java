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
package com.jwebmp.core.htmlbuilder.css.padding;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

/**
 * The CSS margin properties are used to generate space around elements.
 * <p>
 * The margin properties set the size of the white space INSIDE the border.
 * <p>
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class PaddingCSSImpl extends CSSImplementationAdapter<PaddingCSS, PaddingCSSImpl>
        implements CSSImplementationClass<PaddingCSS, PaddingCSSImpl> {

    @CSSDetail(cssName = "padding", cssVersion = CSSVersions.CSS21)
    private PaddingImpl padding;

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
     * Constructs a new getPadding implementation
     */
    public PaddingCSSImpl() {
        // Nothing needed
    }

    /**
     * @return the configured measurement for {@code padding-right}, or {@code null} when unset
     */
    public MeasurementCSSImpl getPaddingRight() {
        return paddingRight;
    }

    /**
     * @param paddingRight the measurement for {@code padding-right} to store, or {@code null} to clear it
     */
    public void setPaddingRight(MeasurementCSSImpl paddingRight) {
        this.paddingRight = paddingRight;
    }

    /**
     * @return the configured keyword for {@code padding-right}, or {@code null} when unset
     */
    public PaddingSetting getPaddingRight$() {
        return paddingRight$;
    }

    /**
     * @param paddingRight$ the keyword for {@code padding-right} to store, or {@code null} to clear it
     */
    public void setPaddingRight$(PaddingSetting paddingRight$) {
        this.paddingRight$ = paddingRight$;
    }

    /**
     * @return the configured measurement for {@code padding-left}, or {@code null} when unset
     */
    public MeasurementCSSImpl getPaddingLeft() {
        return paddingLeft;
    }

    /**
     * @param paddingLeft the measurement for {@code padding-left} to store, or {@code null} to clear it
     */
    public void setPaddingLeft(MeasurementCSSImpl paddingLeft) {
        this.paddingLeft = paddingLeft;
    }

    /**
     * @return the configured keyword for {@code padding-left}, or {@code null} when unset
     */
    public PaddingSetting getPaddingLeft$() {
        return paddingLeft$;
    }

    /**
     * @param paddingLeft$ the keyword for {@code padding-left} to store, or {@code null} to clear it
     */
    public void setPaddingLeft$(PaddingSetting paddingLeft$) {
        this.paddingLeft$ = paddingLeft$;
    }

    /**
     * @return the configured measurement for {@code padding-top}, or {@code null} when unset
     */
    public MeasurementCSSImpl getPaddingTop() {
        return paddingTop;
    }

    /**
     * @param paddingTop the measurement for {@code padding-top} to store, or {@code null} to clear it
     */
    public void setPaddingTop(MeasurementCSSImpl paddingTop) {
        this.paddingTop = paddingTop;
    }

    /**
     * @return the configured keyword for {@code padding-top}, or {@code null} when unset
     */
    public PaddingSetting getPaddingTop$() {
        return paddingTop$;
    }

    /**
     * @param paddingTop$ the keyword for {@code padding-top} to store, or {@code null} to clear it
     */
    public void setPaddingTop$(PaddingSetting paddingTop$) {
        this.paddingTop$ = paddingTop$;
    }

    /**
     * @return the configured measurement for {@code padding-bottom}, or {@code null} when unset
     */
    public MeasurementCSSImpl getPaddingBottom() {
        return paddingBottom;
    }

    /**
     * @param paddingBottom the measurement for {@code padding-bottom} to store, or {@code null} to clear it
     */
    public void setPaddingBottom(MeasurementCSSImpl paddingBottom) {
        this.paddingBottom = paddingBottom;
    }

    /**
     * @return the configured keyword for {@code padding-bottom}, or {@code null} when unset
     */
    public PaddingSetting getPaddingBottom$() {
        return paddingBottom$;
    }

    /**
     * @param paddingBottom$ the keyword for {@code padding-bottom} to store, or {@code null} to clear it
     */
    public void setPaddingBottom$(PaddingSetting paddingBottom$) {
        this.paddingBottom$ = paddingBottom$;
    }

    /**
     * @return the configured configuration for the {@code padding} shorthand, or {@code null} when unset
     */
    public PaddingImpl getPadding() {
        return padding;
    }

    /**
     * @param Padding the configuration for the {@code padding} shorthand to store, or {@code null} to clear it
     */
    public void setPadding(PaddingImpl Padding) {
        padding = Padding;
    }
}
