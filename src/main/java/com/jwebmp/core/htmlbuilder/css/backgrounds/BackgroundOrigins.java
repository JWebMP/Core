/*
 * Copyright (C) 2016 GedMarc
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
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * Definition and Usage
 * <p>
 * <p>
 * The background-clip property specifies the painting area of the background.
 * <p>
 * Default value: border-box
 * <p>
 * Inherited: no
 * <p>
 * Animatable: no. Read about animatable
 * <p>
 * Version: CSS3
 * <p>
 * JavaScript syntax: object.style.backgroundClip="content-box"
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
public enum BackgroundOrigins implements CSSEnumeration<BackgroundOrigins> {
    /**
     * Default value. The background is clipped/starts to the border box
     */
    border_box,
    /**
     * The background is clipped/starts to the padding box
     */
    padding_box,
    /**
     * The background is clipped/starts to the content box
     */
    content_box,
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
        return name().toLowerCase().replace(StaticStrings.CHAR_UNDERSCORE, StaticStrings.CHAR_DASH);
    }

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.backgroundOrigin}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.backgroundOrigin";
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
    public BackgroundOrigins getDefault() {
        return Unset;
    }
}
