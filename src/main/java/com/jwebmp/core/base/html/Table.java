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
