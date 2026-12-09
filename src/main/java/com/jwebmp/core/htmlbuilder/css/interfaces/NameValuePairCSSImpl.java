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

package com.jwebmp.core.htmlbuilder.css.interfaces;

import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;

/**
 * A default name value pair
 *
 * @author ANGELFIRE
 */
public class NameValuePairCSSImpl extends CSSImplementationAdapter<NameValuePairCSS, NameValuePairCSSImpl>
        implements CSSImplementationClass<NameValuePairCSS, NameValuePairCSSImpl> {

    private String name;
    private String value;

    /**
     * @return the name used to render this custom CSS declaration
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the raw property name to use when rendering this custom CSS declaration
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the value used to render this custom CSS declaration
     */
    public String getValue() {
        return value;
    }

    /**
     * @param value the raw property value to use when rendering this custom CSS declaration
     */
    public void setValue(String value) {
        this.value = value;
    }
}
