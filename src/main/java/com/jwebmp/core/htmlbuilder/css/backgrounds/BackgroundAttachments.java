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
package com.jwebmp.core.htmlbuilder.css.backgrounds;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;

/**
 * Definition and Usage
 * <p>
 * <p>
 * The background-attachment property sets whether a background image is fixed or scrolls with the rest of the page.
 * <p>
 * Default value: scroll
 * <p>
 * Inherited: no
 * <p>
 * Animatable: no. Read about animatable
 * <p>
 * Version: CSS1
 * <p>
 * JavaScript syntax: object.style.backgroundAttachment="fixed"
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
public enum BackgroundAttachments implements CSSEnumeration<BackgroundAttachments> {
    /**
     * The background scrolls along with the element. This is default
     */
    Scroll,
    /**
     *
     */
    Fixed,
    /**
     * The background scrolls along with the element's contents
     */
    Local,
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
     * @return {@code style.backgroundAttachment}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.backgroundAttachment";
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
    public BackgroundAttachments getDefault() {
        return Unset;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
