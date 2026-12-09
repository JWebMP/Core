/*
 * Copyright (C) 2016 GedMarc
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
