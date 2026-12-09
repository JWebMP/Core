/*
 * Copyright (C) 2016 GedMarc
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
package com.jwebmp.core.htmlbuilder.css.image;

import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;

/**
 * Any default image
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
public class ImageCSSImpl extends CSSImplementationAdapter<ImageCSS, ImageCSSImpl>
        implements CSSImplementationClass<ImageCSS, ImageCSSImpl> {

    private String value;

    /**
     * Constructs a new instance of the image CSS
     */
    public ImageCSSImpl() {}

    /**
     * Constructs a new image with the given URL
     *
     * @param url
     */
    public ImageCSSImpl(String url) {
        value = url;
    }

    @Override
    @JsonValue
    public String toString() {
        if (value == null || value.isEmpty()) {
            return "";
        } else {
            return "url('" + value + "')";
        }
    }

    /**
     * Returns the raw value
     *
     * @return
     */
    public String value() {
        return value;
    }
}
