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

package com.jwebmp.core.htmlbuilder.css.interfaces;

import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;

/**
 * A default name value pair
 *
 * @author ANGELFIRE
 */
public class NameValuePairCSSImpl extends CSSImplementationAdapter<NameValuePairCSS, NameValuePairCSSImpl>
        implements CSSImplementationClass<NameValuePairCSS, NameValuePairCSSImpl> {

    private String name;
    private String value;

    /**
     * @return the name used to render this custom CSS declaration
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the raw property name to use when rendering this custom CSS declaration
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the value used to render this custom CSS declaration
     */
    public String getValue() {
        return value;
    }

    /**
     * @param value the raw property value to use when rendering this custom CSS declaration
     */
    public void setValue(String value) {
        this.value = value;
    }
}
