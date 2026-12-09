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
package com.jwebmp.core.htmlbuilder.css.borders;

import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSS;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.enumarations.BorderStyles;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSS;

import java.lang.annotation.*;

/**
 * CSS Border Properties
 * <p>
 * The CSS border properties allow you to specify the style, width, and color of an element's border.
 * <p>
 *
 * @author GedMarc
 * @since 18 Jan 2016
 * 		see http://www.w3schools.com/css/css_border.asp
 */
@CSSAnnotationType
@Target({
    ElementType.FIELD,
    ElementType.TYPE,
    ElementType.LOCAL_VARIABLE,
    ElementType.PACKAGE,
    ElementType.METHOD,
    ElementType.TYPE_PARAMETER,
    ElementType.TYPE_USE
})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Documented
public @interface BorderCSS {

    /**
     * The border shorthand property sets all the border properties in one declaration.
     *
     * @return
     */
    Border Border() default @Border;

    /**
     * The border-top shorthand property sets all the top border properties in one declaration.
     *
     * @return
     */
    BorderBottomCSS BorderBottom() default @BorderBottomCSS;

    /**
     * The border-top shorthand property sets all the top border properties in one declaration.
     *
     * @return
     */
    BorderBottomCSS BorderLeft() default @BorderBottomCSS;

    /**
     * The border-top shorthand property sets all the top border properties in one declaration.
     *
     * @return
     */
    BorderBottomCSS BorderRight() default @BorderBottomCSS;

    /**
     * The border-top shorthand property sets all the top border properties in one declaration.
     *
     * @return
     */
    BorderBottomCSS BorderTop() default @BorderBottomCSS;

    /**
     * Sets the color of the bottom border
     *
     * @return
     */
    ColourCSS BorderBottomColor() default @ColourCSS;

    /**
     * Sets the color of the bottom border
     *
     * @return
     */
    ColourNames BorderBottomColor$() default ColourNames.Unset;

    /**
     * Sets the Style of the bottom border
     *
     * @return
     */
    BorderStyles BorderBottomStyle() default BorderStyles.Unset;

    /**
     * Sets the width of the bottom border
     *
     * @return
     */
    MeasurementCSS BorderBottomWidth() default @MeasurementCSS;

    /**
     * Sets the colour of the left border
     *
     * @return
     */
    ColourCSS BorderLeftColor() default @ColourCSS;

    /**
     * Sets the colour of the left border
     *
     * @return
     */
    ColourNames BorderLeftColor$() default ColourNames.Unset;

    /**
     * Sets the style of the left border
     *
     * @return
     */
    BorderStyles BorderLeftStyle() default BorderStyles.Unset;

    /**
     * Sets the width of the left border
     *
     * @return
     */
    MeasurementCSS BorderLeftWidth() default @MeasurementCSS;

    /**
     * Sets the color of the right border
     *
     * @return
     */
    ColourCSS BorderRightColor() default @ColourCSS;

    /**
     * Sets the color of the right border
     *
     * @return
     */
    ColourNames BorderRightColor$() default ColourNames.Unset;

    /**
     * Sets the style of the right border
     *
     * @return
     */
    BorderStyles BorderRightStyle() default BorderStyles.Unset;

    /**
     * Sets the style of the right border
     *
     * @return
     */
    MeasurementCSS BorderRightWidth() default @MeasurementCSS;

    /**
     * Sets the color of the top border
     *
     * @return
     */
    ColourCSS BorderTopColor() default @ColourCSS;

    /**
     * Sets the color of the top border
     *
     * @return
     */
    ColourNames BorderTopColor$() default ColourNames.Unset;

    /**
     * Sets the style of the top border
     *
     * @return
     */
    BorderStyles BorderTopStyle() default BorderStyles.Unset;

    /**
     * Sets the width of the top border
     *
     * @return
     */
    MeasurementCSS BorderTopWidth() default @MeasurementCSS;
}
