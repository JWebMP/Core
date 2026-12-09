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
package com.jwebmp.core.htmlbuilder.css.animatable;

import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;

import java.lang.annotation.*;

/**
 * Definition and Usage
 * <p>
 * Some CSS properties are animatable, meaning that they can be used in animations and transitions.
 * <p>
 * Animatable properties can change gradually from one value to another, like size, numbers, percentage and color. Browser Support
 * <p>
 * The numbers in the table specifies the first browser version that fully support CSS animations.
 * <p>
 * Numbers followed by -webkit-, -moz-, or -o- specify the first version that worked with a prefix.
 *
 * @author GedMarc
 * @since 2016/01/17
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
public @interface AnimateCSS {}
