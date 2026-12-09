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
package com.jwebmp.core.htmlbuilder.css.backgrounds;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * Definition and Usage
 * <p>
 * <p>
 * The background-blend-mode property defines the blending mode of each background layer (Color and/or image).
 * <p>
 * Default value: Normal
 * <p>
 * Inherited: no
 * <p>
 * Animatable: no. Read about animatable
 * <p>
 * Version: CSS3
 * <p>
 * JavaScript syntax: object.style.backgroundBlendMode="Screen"
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
public enum BackgroundBlendMode implements CSSEnumeration<BackgroundBlendMode> {
    /**
     * This is default. Sets the blending mode to Normal
     */
    Normal,
    /**
     * Sets the blending mode to Multiply
     */
    Multiply,
    /**
     * Sets the blending mode to Screen
     */
    Screen,
    /**
     * Sets the blending mode to Overlay
     */
    Overlay,
    /**
     * Sets the blending mode to Darken
     */
    Darken,
    /**
     * Sets the blending mode to Lighten
     */
    Lighten,
    /**
     * Sets the blending mode to Color-dodge
     */
    Color_Dodge,
    /**
     * Sets the blending mode to Saturation
     */
    Saturation,
    /**
     * Sets the blending mode to Color
     */
    Color,
    /**
     * Sets the blending mode to Luminosity
     */
    Luminosity,
    /**
     * Sets this field as not set
     */
    Unset;

    @Override
    public String toString() {
        return name().toLowerCase().replace(StaticStrings.CHAR_UNDERSCORE, '-');
    }

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.backgroundBlendMode}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.backgroundBlendMode";
    }

    /**
     * Returns the CSS version assigned to this enumeration by JWebMP.
     *
     * @return {@link CSSVersions#CSS3}
     */
    @Override
    public CSSVersions getCSSVersion() {
        return CSSVersions.CSS3;
    }

    /**
     * Returns the value exposed by the CSS enumeration.
     *
     * @return the enum constant name with its original case
     */
    @Override
    public String getValue() {
        return name();
    }

    /**
     * Returns the sentinel used to omit a declaration for this enumeration.
     *
     * @return {@link #Unset}
     */
    @Override
    public BackgroundBlendMode getDefault() {
        return Unset;
    }
}
