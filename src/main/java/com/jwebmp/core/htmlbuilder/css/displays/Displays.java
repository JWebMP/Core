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

package com.jwebmp.core.htmlbuilder.css.displays;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;

/**
 * Definition and Usage
 * <p>
 * The display property defines how a certain HTML element should be displayed.
 * Default value: inline Inherited: no Version:
 * CSS1 JavaScript syntax: object.style.display="inline"
 *
 * @author GedMarc
 * @version 1.0
 * @since 2013/01/22
 */
@CSSAnnotationType
public enum Displays implements CSSEnumeration<Displays> {
    /**
     * Default value. Displays an element as an inline element (like &lt;span&gt;)
     */
    Inline,
    /**
     * Displays an element as a block element (like
     * &lt;p&gt;
     * )
     */
    Block,
    /**
     * Displays an element as an block_level flex container. New in CSS3
     */
    Flex,
    /**
     * Displays an element as an inline_level flex container. New in CSS3
     */
    Inline_flex,
    /**
     * The element is displayed as an inline_level table
     */
    Inline_table,
    /**
     * Let the element behave like a &lt;li&gt; element
     */
    List_item,
    /**
     * Displays an element as either block or inline, depending on context
     */
    Run_in,
    /**
     * Let the element behave like a &lt;table&gt; element
     */
    Table,
    /**
     * Let the element behave like a &lt;caption&gt; element
     */
    Table_caption,
    /**
     * Let the element behave like a &lt;colgroup&gt; element
     */
    Table_column_group,
    /**
     * Let the element behave like a &lt;thead&gt; element
     */
    Table_header_group,
    /**
     * Let the element behave like a &lt;tfoot&gt; element
     */
    Table_footer_group,
    /**
     * Let the element behave like a &lt;tbody&gt; element
     */
    Table_row_group,
    /**
     * Let the element behave like a &lt;td&gt; element
     */
    Table_cell,
    /**
     * Let the element behave like a &lt;col&gt; element
     */
    Table_column,
    /**
     * Let the element behave like a &lt;tr&gt; element
     */
    Table_row,
    /**
     * The element will not be displayed at all (has no effect on layout)
     */
    None,
    /**
     * Sets this property to its default value. Read about initial
     */
    Initial,
    /**
     * Inherits this property from its parent element. Read about inherit;
     */
    Inherit,
    /**
     * Sets this field as not set
     */
    Unset;

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.display}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.display";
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
    public Displays getDefault() {
        return Unset;
    }

    @Override
    public String toString() {
        return super.toString().toLowerCase().replaceAll("_", "-");
    }
}
