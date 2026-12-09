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

package com.jwebmp.core.htmlbuilder.css.displays;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;

/**
 * Definition and Usage
 * <p>
 * The position property specifies the type of positioning method used for an element (static, relative, absolute or fixed).
 * Default value: static
 * Inherited: no
 * Version: CSS2
 * JavaScript syntax: object.style.position="absolute"
 *
 * @author GedMarc
 */
@CSSAnnotationType
public enum Positions implements CSSEnumeration<Positions> {
    /**
     * The element is positioned relative to its first positioned (not static) ancestor element
     */
    Absolute,
    /**
     * The element is positioned relative to the browser window
     */
    Fixed,
    /**
     * The element is positioned relative to its normal position, so "left:20" adds 20 pixels to the element's LEFT position
     */
    Relative,
    /**
     * The value of the position property is inherited from the parent element
     */
    Static,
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

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.position}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.position";
    }

    /**
     * Returns the CSS version assigned to this enumeration by JWebMP.
     *
     * @return {@link CSSVersions#CSS1}
     */
    @Override
    public CSSVersions getCSSVersion() {
        return CSSVersions.CSS1;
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
    public Positions getDefault() {
        return Unset;
    }
}
