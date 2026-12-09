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
package com.jwebmp.core.htmlbuilder.css.lists;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * @author GedMarc
 * @since 18 Jan 2016
 */
public enum ListStyleType implements CSSEnumeration<ListStyleType> {
    /**
     * Default value. The marker is a filled circle
     */
    disc,
    /**
     * The marker is traditional Armenian numbering
     */
    armenian,
    /**
     * The marker is a circle
     */
    circle,
    /**
     * The marker is plain ideographic numbers
     */
    cjk_ideographic,
    /**
     * The marker is a number
     */
    decimal,
    /**
     * The marker is a number with leading zeros (01, 02, 03, etc.)
     */
    decimal_leading_zero,
    /**
     * The marker is traditional Georgian numbering
     */
    georgian,
    /**
     * The marker is traditional Hebrew numbering
     */
    hebrew,
    /**
     * The marker is traditional Hiragana numbering
     */
    hiragana,
    /**
     * The marker is traditional Hiragana iroha numbering
     */
    hiragana_iroha,
    /**
     * The marker is traditional Katakana numbering
     */
    katakana,
    /**
     * The marker is traditional Katakana iroha numbering
     */
    katakana_iroha,
    /**
     * The marker is lower_alpha (a, b, c, d, e, etc.)
     */
    lower_alpha,
    /**
     * The marker is lower_greek
     */
    lower_greek,
    /**
     * The marker is lower_latin (a, b, c, d, e, etc.)
     */
    lower_latin,
    /**
     * The marker is lower_roman (i, ii, iii, iv, v, etc.)
     */
    lower_roman,
    /**
     * No marker is shown
     */
    none,
    /**
     * The marker is a square
     */
    square,
    /**
     * The marker is upper_alpha (A, B, C, D, E, etc.)
     */
    upper_alpha,
    /**
     * The marker is upper_latin (A, B, C, D, E, etc.)
     */
    upper_latin,
    /**
     * The marker is upper_roman (I, II, III, IV, V, etc.)
     */
    upper_roman,
    /**
     * Sets this field as not set
     */
    Unset;

    @Override
    public String toString() {
        return name().toLowerCase().replace(StaticStrings.CHAR_UNDERSCORE, StaticStrings.CHAR_DASH);
    }

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.listStyleType}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.listStyleType";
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
    public ListStyleType getDefault() {
        return Unset;
    }
}
