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
import com.jwebmp.core.base.html.attributes.TableCellAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.TableRowChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.base.html.interfaces.children.TableHeaderGroupChildren;

import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML {@code th} that labels table cells. Use {@code scope} to specify the row or column the
 * header describes.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/tables.html#the-th-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class TableHeaderCell<J extends TableHeaderCell<J>>
        extends Component<GlobalChildren, TableCellAttributes, GlobalFeatures, GlobalEvents, J>
        implements TableRowChildren, TableHeaderGroupChildren {

    /**
     * Constructs a normal table cell
     */
    public TableHeaderCell() {
        this((GlobalChildren) null);
    }

    /**
     * Constructs a table cell with the given child.
     *
     * @param dataDisplay
     * 		The component that is a child
     */
    public TableHeaderCell(GlobalChildren dataDisplay) {
        super(ComponentTypes.TableCell);
        if (dataDisplay != null) {
            add(dataDisplay);
        }
        setTag("th");
    }

    /**
     * A paragraph as a child. Good for testing or Render on Load
     *
     * @param dataDisplay
     */
    public TableHeaderCell(String dataDisplay) {
        this(new Paragraph<>(dataDisplay).setTextOnly(true));
    }

    /**
     * Returns this table cell column span
     *
     * @return Integer of Column Span
     */
    public int getColumnSpan() {
        String s = getAttribute(TableCellAttributes.ColSpan);
        if (s == null || s.isEmpty()) {
            s = "0";
        }
        return Integer.parseInt(s);
    }

    /**
     * Sets the {@code colspan} attribute on this table header cell. The supplied integer is rendered directly.
     *
     * @param columnSpan the number of columns spanned (1 through 1000)
     * @return this header cell
     * @see <a href="https://html.spec.whatwg.org/multipage/tables.html#attr-tdth-colspan">HTML colspan
     *     attribute</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setColumnSpan(int columnSpan) {
        addAttribute(TableCellAttributes.ColSpan, columnSpan);
        return (J) this;
    }

    /**
     * Gets this table cells row span
     *
     * @return Integer of Row Span
     */
    public int getRowSpan() {
        return Integer.parseInt(getAttribute(TableCellAttributes.RowSpan));
    }

    /**
     * Sets the {@code rowspan} attribute on this table header cell. The supplied integer is rendered directly.
     *
     * @param rowSpan the number of rows spanned (0 through 65534, where 0 spans the remaining rows in the row
     *     group)
     * @return this header cell
     * @see <a href="https://html.spec.whatwg.org/multipage/tables.html#attr-tdth-rowspan">HTML rowspan
     *     attribute</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setRowSpan(int rowSpan) {
        addAttribute(TableCellAttributes.RowSpan, Integer.toString(rowSpan));
        return (J) this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public J add(@NotNull String textToAdd) {
        setText(textToAdd);
        return (J) this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public J add(String textToAdd, boolean inline) {
        setText(textToAdd);
        return (J) this;
    }
}
