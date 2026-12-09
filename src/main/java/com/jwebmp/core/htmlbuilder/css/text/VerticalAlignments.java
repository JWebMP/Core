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
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * Definition and Usage
 * <p>
 * The vertical-align property sets the vertical alignment of an element.
 * Default value: baseline
 * Inherited: no
 * Version: CSS1
 * JavaScript syntax: object.style.verticalAlign="bottom"
 *
 * @author GedMarc
 */
public enum VerticalAlignments implements CSSEnumeration<VerticalAlignments> {
    /**
     * Align the baseline of the element with the baseline of the parent element. This is default
     */
    Baseline,
    /**
     * Aligns the element as it was subscript
     */
    Sub,
    /**
     * Aligns the element as it was superscript
     */
    Super,
    /**
     * The top of the element is aligned with the top of the tallest element on the line
     */
    Top,
    /**
     * The top of the element is aligned with the top of the parent element's font
     */
    Text_Top,
    /**
     * The element is placed in the middle of the parent element
     */
    Middle,
    /**
     * The bottom of the element is aligned with the lowest element on the line
     */
    Bottom,
    /**
     * The bottom of the element is aligned with the bottom of the parent element's font
     */
    Text_Bottom,
    /**
     * Specifies that the value of the vertical-align property should be inherited from the parent element
     */
    Inherited,
    /**
     * Sets this field as not set
     */
    Unset;

    @Override
    public String toString() {
        return super.toString().toLowerCase().replace(StaticStrings.CHAR_UNDERSCORE, StaticStrings.CHAR_DASH);
    }

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.verticalAlign}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.verticalAlign";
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
    public VerticalAlignments getDefault() {
        return Unset;
    }
}
