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
package com.jwebmp.core.htmlbuilder.css.annotations;

import com.jwebmp.core.htmlbuilder.css.interfaces.NameValuePairCSS;
import com.jwebmp.core.htmlbuilder.css.interfaces.NameValuePairCSSImpl;

import java.lang.annotation.Annotation;

/**
 * Any custom CSS Implementation
 *
 * @author GedMarc
 * @version 1.0
 * @since Nov 20, 2016
 */
public class CustomCSSImpl implements CustomCSS {

    private NameValuePairCSSImpl[] value;

    /**
     * Any custom CSS implementation
     */
    public CustomCSSImpl() {
        // No Coniguration Needed
    }

    @Override
    public Class<? extends Annotation> annotationType() {
        return CustomCSS.class;
    }

    /**
     * use getValue
     *
     * @return
     */
    @Override
    public NameValuePairCSS[] value() {
        return new NameValuePairCSS[] {};
    }

    /**
     * @return the live array of custom name/value declarations, or {@code null} when unset
     */
    public NameValuePairCSSImpl[] getValue() {
        return value;
    }

    /**
     * Replaces the declarations supplied for this custom CSS block.
     *
     * @param value the replacement array held by reference, or {@code null} to clear it
     */
    public void setValue(NameValuePairCSSImpl[] value) {
        this.value = value;
    }
}
