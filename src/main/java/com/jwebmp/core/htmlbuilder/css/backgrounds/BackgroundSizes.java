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
import com.jwebmp.core.htmlbuilder.css.animatable.AnimateCSS;

/**
 * Definition and Usage
 * <p>
 * <p>
 * The background-size property specifies the size of the background images.
 * <p>
 * Default value: auto
 * <p>
 * Inherited: no
 * <p>
 * Animatable: yes. Read about animatable
 * <p>
 * Try it
 * <p>
 * Version: CSS3
 * <p>
 * JavaScript syntax: object.style.backgroundSize="60px 120px"
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
@AnimateCSS
public enum BackgroundSizes implements CSSEnumeration<BackgroundSizes> {
    /**
     * Default value. The background-image contains its width and height
     */
    Auto,
    /**
     * Scale the background image to be as large as possible so that the background area is completely covered by the background image. Some parts of the background image may not
     * be in view within the
     * background positioning area
     */
    Cover,
    /**
     * Scale the image to the largest size such that both its width and its height can fit inside the content area
     */
    Contain,
    /**
     * Sets this property to its default value
     * <p>
     * see http://www.w3schools.com/cssref/css_initial.asp
     */
    Initial,
    /**
     * Inherits this property from its parent element.
     * <p>
     * see http://www.w3schools.com/cssref/css_inherit.asp
     */
    Inherit,
    /**
     * Sets this field as not set
     */
    Unset;

    @Override
    public String toString() {
        return name().toLowerCase();
    }

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.backgroundSize}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.backgroundSize";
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
    public BackgroundSizes getDefault() {
        return Unset;
    }
}
