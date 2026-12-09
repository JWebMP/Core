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
 * The overflow property specifies what happens if content overflows an element's box.
 * Default value: visible
 * Inherited: no
 * Animatable: no. Read about animatable
 * Version: CSS2
 * JavaScript syntax: object.style.overflow="scroll"
 *
 * @author GedMarc
 */
@CSSAnnotationType
public enum Overflows implements CSSEnumeration<Overflows> {
    /**
     * If overflow is clipped, a scroll-bar should be added to see the rest of the content
     */
    Auto,
    /**
     * The overflow is clipped, and the rest of the content will be invisible
     */
    Hidden,
    /**
     * The overflow is clipped, but a scroll-bar is added to see the rest of the content
     */
    Scroll,
    /**
     * The overflow is not clipped. It renders outside the element's box. This is default
     */
    Visible,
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
     * @return {@code style.overflow}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.overflow";
    }

    /**
     * Returns the CSS version assigned to this enumeration by JWebMP.
     *
     * @return {@link CSSVersions#CSS2}
     */
    @Override
    public CSSVersions getCSSVersion() {
        return CSSVersions.CSS2;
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
    public Overflows getDefault() {
        return Unset;
    }
}
