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
package com.jwebmp.core.htmlbuilder.css.tables;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;

/**
 * Definition and Usage
 * <p>
 * The border-collapse property sets whether the table borders are collapsed into a single border or detached as in standard HTML.
 * Default value: separate
 * Inherited: yes
 * Animatable: no. Read about animatable
 * Version: CSS2
 * JavaScript syntax: object.style.borderCollapse="collapse"
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
@CSSAnnotationType
public enum TableLayouts implements CSSEnumeration<TableLayouts> {
    /**
     * Automatic table layout algorithm (this is default):
     * <p>
     * The column width is set by the widest unbreakable content in the cells
     * Can be slow, since it needs to read through all the content in the table, before determining the final layout
     * <p>
     */
    Auto,
    /**
     * Fixed table layout algorithm:
     * <p>
     * The horizontal layout only depends on the table's width and the width of the columns, not the contents of the cells
     * Allows a browser to lay out the table faster than the automatic table layout
     * The browser can begin to display the table once the first row has been received
     * <p>
     */
    Fixed,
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

    TableLayouts() {}

    @Override
    public String toString() {
        return name().toLowerCase();
    }

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.emptyCells}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.emptyCells";
    }

    /**
     * Returns the CSS version assigned to this enumeration by JWebMP.
     *
     * @return {@link CSSVersions#CSS2}
     */
    @Override
    public CSSVersions getCSSVersion() {
        return CSSVersions.CSS2;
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
    public TableLayouts getDefault() {
        return Unset;
    }
}
