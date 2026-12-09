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
