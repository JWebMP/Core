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
 * The text-decoration property specifies the decoration added to text.
 * <p>
 * Note: The color of the decoration should be set by the "color" property.
 * Default value: none
 * Inherited: no
 * Version: CSS1
 * JavaScript syntax: object.style.textDecoration="overline"
 *
 * @author GedMarc
 */
public enum TextDecorations implements CSSEnumeration<TextDecorations> {
    /**
     * Defines a normal text. This is default
     */
    None,
    /**
     * Defines underlined text
     */
    Underline,
    /**
     * Defines overline text
     */
    Overline,
    /**
     * Strike through text
     */
    Line_Through,
    /**
     * Blink Text
     * Note: The "blink" value is not supported in IE, Chrome, or Safari.
     */
    Blink,
    /**
     * Specifies that the value of the text-decoration property should be inherited from the parent element
     * Note: The value "inherit" is not supported in IE7 and earlier. IE8 requires a !DOCTYPE. IE9 supports "inherit".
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
     * @return {@code style.textDecoration}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.textDecoration";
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
    public TextDecorations getDefault() {
        return Unset;
    }
}
