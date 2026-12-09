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

package com.jwebmp.core.htmlbuilder.css.colours;

import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationValue;

/**
 * Defines a Colour by anything
 *
 * @author GedMarc
 */
public class ColourCSSImpl extends CSSImplementationAdapter<ColourCSS, ColourCSSImpl>
        implements CSSImplementationValue, CSSImplementationClass<ColourCSS, ColourCSSImpl> {
    /**
     * The actual value
     */
    private String value;

    /**
     * Constructs a new Colour CSS
     */
    public ColourCSSImpl() {
        // No need for anything here
    }

    /**
     * Constructs a new colour with a value
     *
     * @param value
     */
    public ColourCSSImpl(String value) {
        this.value = value;
    }

    /**
     * Stores the given CSS color text directly.
     *
     * @param value the color text, or {@code null} to clear it
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Stores the CSS color text obtained from the supplied RGBA color.
     *
     * @param value the RGBA color to read
     * @return this color
     * @throws NullPointerException if {@code value} is null
     */
    public ColourCSSImpl setValue(ColourRGBAImpl value) {
        this.value = new ColourRGBAImpl()
                .setBlue(value.Blue())
                .setGreen(value.Green())
                .setRed(value.Red())
                .setAlpha(value.Alpha())
                .toString();
        return this;
    }

    /**
     * Stores the CSS color text obtained from the supplied color wrapper.
     *
     * @param value the color wrapper to read
     * @return this color
     * @throws NullPointerException if {@code value} is null
     */
    public ColourCSSImpl setValue(ColourCSSImpl value) {
        this.value = value.value();
        return this;
    }

    @JsonValue
    /**
     * Returns the actual value
     *
     * @return
     */
    public String value() {
        return value;
    }

    /**
     * Stores the CSS color text obtained from the supplied named color.
     *
     * @param value the named color to read
     * @return this color
     * @throws NullPointerException if {@code value} is null
     */
    public ColourCSSImpl setValue(ColourNames value) {
        this.value = value.toString();
        return this;
    }

    /**
     * Stores the CSS color text obtained from the supplied hexadecimal color.
     *
     * @param value the hexadecimal color to read
     * @return this color
     * @throws NullPointerException if {@code value} is null
     */
    public ColourCSSImpl setValue(ColourHexImpl value) {
        this.value = value.toString();
        return this;
    }

    /**
     * Stores the CSS color text obtained from the supplied RGB color.
     *
     * @param value the RGB color to read
     * @return this color
     * @throws NullPointerException if {@code value} is null
     */
    public ColourCSSImpl setValue(ColourRGBImpl value) {
        this.value = new ColourRGBImpl()
                .setBlue(value.Blue())
                .setGreen(value.Green())
                .setRed(value.Red())
                .toString();
        return this;
    }

    /**
     * Returns the value of this colour
     *
     * @return
     */
    @Override
    public String toString() {
        return value == null ? "" : value;
    }
}
