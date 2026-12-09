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
 * The white-space property specifies how white-space inside an element is handled.
 * Default value: normal
 * Inherited: yes
 * Version: CSS1
 * JavaScript syntax: object.style.whiteSpace="pre"
 *
 * @author GedMarc
 */
public enum WhiteSpacing implements CSSEnumeration<WhiteSpacing> {
    /**
     * Sequences of whitespace will collapse into a single whitespace. Text will wrap when necessary. This is default
     */
    Normal,
    /**
     * Sequences of whitespace will collapse into a single whitespace.
     * Text will never wrap to the next line. The text continues on the same line until a br/ tag is encountered
     */
    NoWrap,
    /**
     * Whitespace is preserved by the browser. Text will only wrap on line breaks Acts like the pre tag in HTML
     */
    Pre,
    /**
     * Sequences of whitespace will collapse into a single whitespace. Text will wrap when necessary, and on line breaks
     */
    Pre_Line,
    /**
     * Whitespace is preserved by the browser. Text will wrap when necessary, and on line breaks
     */
    Pre_Wrap,
    /**
     * Specifies that the value of the white-space property should be inherited from the parent element
     */
    Inherit,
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
     * @return {@code style.whiteSpace}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.whiteSpace";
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
    public WhiteSpacing getDefault() {
        return Unset;
    }
}
