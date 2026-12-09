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
@CSSAnnotationType
@Documented
public @interface BorderBottomCSS {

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
}
