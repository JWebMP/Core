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

package com.jwebmp.core.htmlbuilder.css.fonts;

import com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSS;

import java.lang.annotation.*;

/**
 * The CSS font properties define the font family, boldness, size, and the style of a text.
 * <p>
 * see http://www.w3schools.com/css/css_font.asp
 *
 * @author GedMarc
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
public @interface FontsCSS {

    /**
     * The font-family property specifies the font for an element.
     *
     * @return
     */
    FontFamilies FontFamily() default FontFamilies.Unset;

    /**
     * Specifies the font size of text
     *
     * @return
     */
    MeasurementCSS FontSize() default @MeasurementCSS;

    /**
     * The font-style property specifies the font style for a text.
     *
     * @return
     */
    FontStyles FontStyle() default FontStyles.Unset;

    /**
     * The font-variant property specifies whether or not a text should be displayed in a small-caps font.
     *
     * @return
     */
    FontVariants FontVariant() default FontVariants.Unset;

    /**
     * Specifies the weight of a font
     *
     * @return
     */
    FontWeights FontWeight() default FontWeights.Unset;

    /**
     * Specifies the weight of a font
     *
     * @return
     */
    int FontWeight$() default CSSPropertiesFactory.DefaultIntValue;
}
