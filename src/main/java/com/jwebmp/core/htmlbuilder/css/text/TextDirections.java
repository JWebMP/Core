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
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;

/**
 * Definition and Usage
 * <p>
 * The direction property specifies the text direction/writing direction.
 * Default value: ltr
 * Inherited: yes
 * Version: CSS2
 * JavaScript syntax: object.style.direction="rtl"
 *
 * @author GedMarc
 */
public enum TextDirections implements CSSEnumeration<TextDirections> {
    /**
     * The writing direction is right-to-left
     */
    Rtl,
    /**
     * The writing direction is left-to-right. This is default
     */
    Ltr,
    /**
     * Specifies that the value of the direction property should be inherited from the parent element
     */
    Inherited,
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
     * @return {@code style.textDecoration}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.textDecoration";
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
    public TextDirections getDefault() {
        return Unset;
    }
}
