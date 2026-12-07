/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
