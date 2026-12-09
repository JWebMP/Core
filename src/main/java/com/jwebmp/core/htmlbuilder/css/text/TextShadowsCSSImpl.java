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
package com.jwebmp.core.htmlbuilder.css.text;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSSImpl;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

/**
 * Defines text shadows
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
@SuppressWarnings("unused")
public class TextShadowsCSSImpl extends CSSImplementationAdapter<TextShadows, TextShadowsCSSImpl>
        implements CSSImplementationClass<TextShadows, TextShadowsCSSImpl> {

    @CSSDetail(cssName = "h-shadow", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl hShadow;

    @CSSDetail(cssName = "v-shadow", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl vShadow;

    @CSSDetail(cssName = "blur-radius", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl blurRadius;

    @CSSDetail(cssName = "color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl color;

    /**
     * Constructs a new text shadow instance
     */
    public TextShadowsCSSImpl() {
        // No configuration needed
    }

    /**
     * @return the configured horizontal shadow offset, or {@code null} when unset
     */
    public MeasurementCSSImpl getHShadow() {
        return hShadow;
    }

    /**
     * @return the configured vertical shadow offset, or {@code null} when unset
     */
    public MeasurementCSSImpl getVShadow() {
        return vShadow;
    }

    /**
     * @return the configured shadow blur measurement, or {@code null} when unset
     */
    public MeasurementCSSImpl getBlurRadius() {
        return blurRadius;
    }

    /**
     * @param blurRadius the shadow blur measurement to store, or {@code null} to clear it
     */
    public void setBlurRadius(MeasurementCSSImpl blurRadius) {
        this.blurRadius = blurRadius;
    }

    /**
     * @return the configured shadow color, or {@code null} when unset
     */
    public ColourCSSImpl getColour() {
        return color;
    }

    /**
     * @param Color the shadow color to store, or {@code null} to clear it
     */
    public void setColour(ColourCSSImpl Color) {
        color = Color;
    }

    /**
     * Required. The position of the horizontal shadow. Negative values are allowed
     * <p>
     *
     * @param hShadow
     */
    public void sethShadow(MeasurementCSSImpl hShadow) {
        this.hShadow = hShadow;
    }

    /**
     * Required. The position of the vertical shadow. Negative values are allowed
     * <p>
     *
     * @param vShadow
     */
    public void setvShadow(MeasurementCSSImpl vShadow) {
        this.vShadow = vShadow;
    }
}
