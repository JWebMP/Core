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
 * Definition and Usage<p>
 * <p>
 * The text-align property specifies the horizontal alignment of text in an element.<p>
 * Default value: left if direction is ltr, and right if direction is rtl<p>
 * Inherited: yes<p>
 * Version: CSS1<p>
 * JavaScript syntax: 	object.style.textAlign="right"
 * <p>
 *
 * @author GedMarc
 */
public enum TextAlignments implements CSSEnumeration<TextAlignments> {
    /**
     * Aligns the text to the left
     */
    Left,
    /**
     * Aligns the text to the Center
     */
    Center,
    /**
     * Aligns the text to the Right
     */
    Right,
    /**
     * Remove Field
     */
    None,
    /**
     * Stretches the lines so that each line has equal width (like in newspapers and magazines)
     */
    Justify,
    /**
     * Specifies that the value of the text-align property should be inherited from the parent element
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
     * This value supplies no JavaScript style member.
     *
     * @throws UnsupportedOperationException whenever called
     */
    @Override
    public String getJavascriptSyntax() {
        throw new UnsupportedOperationException(
                "Not supported yet."); // To change body of generated methods, choose Tools | Templates.
    }

    /**
     * This value supplies no CSS version metadata.
     *
     * @throws UnsupportedOperationException whenever called
     */
    @Override
    public CSSVersions getCSSVersion() {
        throw new UnsupportedOperationException(
                "Not supported yet."); // To change body of generated methods, choose Tools | Templates.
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
    public TextAlignments getDefault() {
        return Unset;
    }
}
