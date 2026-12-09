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
package com.jwebmp.core.htmlbuilder.css.text;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * Definition and Usage
 * <p>
 * The unicode-bidi property is used together with the direction property to set or return whether the text should be overridden to support multiple languages in the same document.
 * Default value: Normal
 * Inherited: yes
 * Animatable: no. Read about animatable
 * Version: CSS2
 * JavaScript syntax: object.style.unicodeBidi="bidi-override"
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public enum UnicodeBidis implements CSSEnumeration<UnicodeBidis> {
    /**
     * Does not use an additional level of embedding. This is default
     */
    /**
     * Does not use an additional level of embedding. This is default
     */
    Normal,
    /**
     * Creates an additional level of embedding
     */
    Embed,
    /**
     * Creates an additional level of embedding. Reordering depends on the direction property
     */
    Bidi_Override,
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

    UnicodeBidis() {
        // No configuration
    }

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.unicodeBidi}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.unicodeBidi";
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
    public UnicodeBidis getDefault() {
        return Unset;
    }

    @Override
    public String toString() {
        return name().toLowerCase().replace(StaticStrings.CHAR_UNDERSCORE, StaticStrings.CHAR_DASH);
    }
}
