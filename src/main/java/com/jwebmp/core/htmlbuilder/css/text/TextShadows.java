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
package com.jwebmp.core.htmlbuilder.css.text;

import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSS;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSS;

import java.lang.annotation.*;

/**
 * @author GedMarc
 * @since 18 Jan 2016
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
public @interface TextShadows {

    /**
     * Required. The position of the horizontal shadow. Negative values are allowed
     *
     * @return
     */
    MeasurementCSS HShadow();

    /**
     * Required. The position of the vertical shadow. Negative values are allowed
     *
     * @return
     */
    MeasurementCSS VShadow();

    /**
     * Optional. The blur radius. Default value is 0
     *
     * @return
     */
    MeasurementCSS BlurRadius() default @MeasurementCSS;

    /**
     * Optional. The color of the shadow. Look at CSS Color Values for a complete list of possible color values
     *
     * @return
     */
    ColourCSS Color() default @ColourCSS;
}
