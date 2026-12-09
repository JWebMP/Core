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

package com.jwebmp.core.htmlbuilder.css;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;

import java.lang.annotation.*;

/**
 * Defines CSS Details.
 * Marks for copy between objects
 *
 * @author GedMarc
 * @version 1.0
 * @since Nov 18, 2016
 */
@Target({ElementType.FIELD, ElementType.TYPE, ElementType.LOCAL_VARIABLE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@CSSAnnotationType
@Documented
public @interface CSSDetail {
    /**
     * The CSS Version this field applies to. Default 2.1
     *
     * @return
     */
    CSSVersions cssVersion() default CSSVersions.CSS21;

    /**
     * The name of this CSS class
     *
     * @return
     */
    String cssName() default "";

    /**
     * The JSon name
     *
     * @return
     */
    String jsonName() default "";

    /**
     * The JavaScript name
     *
     * @return
     */
    String jsName() default "";

    /**
     * Tooltip if any
     *
     * @return
     */
    String tooltip() default "";

    /**
     * What to do display when falling back
     *
     * @return
     */
    String fallback() default "";

    /**
     * Referenced Field Name
     *
     * @return
     */
    String field() default "";

    /**
     * Whether or not this tag is flagged as important
     *
     * @return
     */
    boolean isImportant() default false;
}
