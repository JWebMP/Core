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
package com.jwebmp.core.htmlbuilder.css.margins;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.enumarations.MarginSetting;
import com.jwebmp.core.htmlbuilder.css.interfaces.CSSShortHand;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * To shorten the code, it is possible to specify all the margin properties in one property.
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class MarginImpl extends CSSImplementationAdapter<Margin, MarginImpl>
        implements CSSImplementationClass<Margin, MarginImpl>, CSSShortHand {

    @CSSDetail(cssName = "margin-right", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl marginRight;

    @CSSDetail(cssName = "margin-right", cssVersion = CSSVersions.CSS21)
    private MarginSetting marginRight$;

    @CSSDetail(cssName = "margin-left", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl marginLeft;

    @CSSDetail(cssName = "margin-left", cssVersion = CSSVersions.CSS21)
    private MarginSetting marginLeft$;

    @CSSDetail(cssName = "margin-top", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl marginTop;

    @CSSDetail(cssName = "margin-top", cssVersion = CSSVersions.CSS21)
    private MarginSetting marginTop$;

    @CSSDetail(cssName = "margin-bottom", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl marginBottom;

    @CSSDetail(cssName = "margin-bottom", cssVersion = CSSVersions.CSS21)
    private MarginSetting marginBottom$;

    /**
     * Creates a new instance of the margin impl
     */
    public MarginImpl() {
        // No configuration needed
    }

    @Override
    public String toString() {
        String out = "";
        out += marginTop + StaticStrings.STRING_SPACE;
        out += marginTop$ + StaticStrings.STRING_SPACE;
        out += marginRight + StaticStrings.STRING_SPACE;
        out += marginRight$ + StaticStrings.STRING_SPACE;
        out += marginBottom + StaticStrings.STRING_SPACE;
        out += marginBottom$ + StaticStrings.STRING_SPACE;
        out += marginLeft + StaticStrings.STRING_SPACE;
        out += marginLeft$ + StaticStrings.STRING_SPACE;
        out = out.replaceAll("null", StaticStrings.STRING_EMPTY);
        out = out.trim();
        return out;
    }

    /**
     * @return the configured measurement for {@code margin-right} used in the shorthand, or {@code null} when unset
     */
    public MeasurementCSSImpl getMarginRight() {
        return marginRight;
    }

    /**
     * @param marginRight the measurement for {@code margin-right} used in the shorthand to store, or {@code null}
     *     to clear it
     */
    public void setMarginRight(MeasurementCSSImpl marginRight) {
        this.marginRight = marginRight;
    }

    /**
     * @return the configured keyword for {@code margin-right} used in the shorthand, or {@code null} when unset
     */
    public MarginSetting getMarginRight$() {
        return marginRight$;
    }

    /**
     * @param marginRight$ the keyword for {@code margin-right} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setMarginRight$(MarginSetting marginRight$) {
        this.marginRight$ = marginRight$;
    }

    /**
     * @return the configured measurement for {@code margin-left} used in the shorthand, or {@code null} when unset
     */
    public MeasurementCSSImpl getMarginLeft() {
        return marginLeft;
    }

    /**
     * @param marginLeft the measurement for {@code margin-left} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setMarginLeft(MeasurementCSSImpl marginLeft) {
        this.marginLeft = marginLeft;
    }

    /**
     * @return the configured keyword for {@code margin-left} used in the shorthand, or {@code null} when unset
     */
    public MarginSetting getMarginLeft$() {
        return marginLeft$;
    }

    /**
     * @param marginLeft$ the keyword for {@code margin-left} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setMarginLeft$(MarginSetting marginLeft$) {
        this.marginLeft$ = marginLeft$;
    }

    /**
     * @return the configured measurement for {@code margin-top} used in the shorthand, or {@code null} when unset
     */
    public MeasurementCSSImpl getMarginTop() {
        return marginTop;
    }

    /**
     * @param marginTop the measurement for {@code margin-top} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setMarginTop(MeasurementCSSImpl marginTop) {
        this.marginTop = marginTop;
    }

    /**
     * @return the configured keyword for {@code margin-top} used in the shorthand, or {@code null} when unset
     */
    public MarginSetting getMarginTop$() {
        return marginTop$;
    }

    /**
     * @param marginTop$ the keyword for {@code margin-top} used in the shorthand to store, or {@code null} to clear
     *     it
     */
    public void setMarginTop$(MarginSetting marginTop$) {
        this.marginTop$ = marginTop$;
    }

    /**
     * @return the configured measurement for {@code margin-bottom} used in the shorthand, or {@code null} when
     *     unset
     */
    public MeasurementCSSImpl getMarginBottom() {
        return marginBottom;
    }

    /**
     * @param marginBottom the measurement for {@code margin-bottom} used in the shorthand to store, or {@code null}
     *     to clear it
     */
    public void setMarginBottom(MeasurementCSSImpl marginBottom) {
        this.marginBottom = marginBottom;
    }

    /**
     * @return the configured keyword for {@code margin-bottom} used in the shorthand, or {@code null} when unset
     */
    public MarginSetting getMarginBottom$() {
        return marginBottom$;
    }

    /**
     * @param marginBottom$ the keyword for {@code margin-bottom} used in the shorthand to store, or {@code null} to
     *     clear it
     */
    public void setMarginBottom$(MarginSetting marginBottom$) {
        this.marginBottom$ = marginBottom$;
    }
}
