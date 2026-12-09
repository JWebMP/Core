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
package com.jwebmp.core.base.html;

import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.TableAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.TableChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML {@code table} for tabular data. Add rows and cells, with optional caption, header,
 * body, and footer groups. The spacing and padding properties emit legacy attributes.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/tables.html#the-table-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Table<J extends Table<J>>
        extends Component<TableChildren, TableAttributes, GlobalFeatures, GlobalEvents, J> {

    /**
     * Constructs an Empty Table
     */
    public Table() {
        super(ComponentTypes.Table.getComponentTag(), ComponentTypes.Table, false);
    }

    /**
     * @return the legacy {@code cellspacing} value, or zero if unset
     * @throws NumberFormatException if the attribute contains a non-integer value
     */
    public int getCellSpacing() {
        return getAttribute(TableAttributes.CellSpacing, 0);
    }

    /**
     * Sets the legacy {@code cellspacing} attribute. Use CSS {@code border-spacing} for new markup.
     *
     * @param cellSpacing the distance between cells in pixels
     * @return this table
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setCellSpacing(int cellSpacing) {
        addAttribute(TableAttributes.CellSpacing, cellSpacing);
        return (J) this;
    }

    /**
     * @return the legacy {@code cellpadding} value, or zero if unset
     * @throws NumberFormatException if the attribute contains a non-integer value
     */
    public int getCellPadding() {
        return getAttribute(TableAttributes.CellPadding, 0);
    }

    /**
     * Sets the legacy {@code cellpadding} attribute. Apply CSS {@code padding} to cells for new markup.
     *
     * @param cellPadding the distance in pixels between each cell border and its content
     * @return this table
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setCellPadding(int cellPadding) {
        addAttribute(TableAttributes.CellPadding, cellPadding);
        return (J) this;
    }
}
