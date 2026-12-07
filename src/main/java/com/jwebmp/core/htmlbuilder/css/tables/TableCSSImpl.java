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
package com.jwebmp.core.htmlbuilder.css.tables;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

/**
 * The look of an HTML table can be greatly improved with CSS:
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class TableCSSImpl extends CSSImplementationAdapter<TableCSS, TableCSSImpl>
        implements CSSImplementationClass<TableCSS, TableCSSImpl> {

    @CSSDetail(cssName = "border-collapse", cssVersion = CSSVersions.CSS21)
    private TableBorderCollapse borderCollapse;

    @CSSDetail(cssName = "table-caption-side", cssVersion = CSSVersions.CSS21)
    private TableCaptionSides tableCaptionSide;

    @CSSDetail(cssName = "border-spacing", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl borderSpacing;

    /**
     * Constructs a new Table CSS class
     */
    public TableCSSImpl() {
        // Nothing needed
    }

    /**
     * @return the configured table border model, or {@code null} when unset
     */
    public TableBorderCollapse getBorderCollapse() {
        return borderCollapse;
    }

    /**
     * @param borderCollapse the table border model to store, or {@code null} to clear it
     */
    public void setBorderCollapse(TableBorderCollapse borderCollapse) {
        this.borderCollapse = borderCollapse;
    }

    /**
     * @return the configured side on which to place the table caption, or {@code null} when unset
     */
    public TableCaptionSides getTableCaptionSide() {
        return tableCaptionSide;
    }

    /**
     * @param tableCaptionSide the side on which to place the table caption to store, or {@code null} to clear it
     */
    public void setTableCaptionSide(TableCaptionSides tableCaptionSide) {
        this.tableCaptionSide = tableCaptionSide;
    }

    /**
     * @return the configured distance between separate table-cell borders, or {@code null} when unset
     */
    public MeasurementCSSImpl getBorderSpacing() {
        return borderSpacing;
    }

    /**
     * @param borderSpacing the distance between separate table-cell borders to store, or {@code null} to clear it
     */
    public void setBorderSpacing(MeasurementCSSImpl borderSpacing) {
        this.borderSpacing = borderSpacing;
    }
}
