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
import com.jwebmp.core.htmlbuilder.css.annotations.CustomCSS;

/**
 * Any custom css record you want
 *
 * @author ANGELFIRE
 */
public class CustomCSSImpl extends CSSImplementationAdapter<CustomCSS, CustomCSSImpl>
        implements CSSImplementationClass<CustomCSS, CustomCSSImpl> {

    private NameValuePairCSSImpl[] valuePair;

    /**
     * A Name Value Pair for CSS Properties
     *
     * @return
     */
    public NameValuePairCSSImpl[] value() {
        return valuePair;
    }

    /**
     * Sets the name value pair
     *
     * @param valuePair
     */
    public void setvalue(NameValuePairCSS[] valuePair) {
        this.valuePair = (NameValuePairCSSImpl[]) valuePair;
    }
}
