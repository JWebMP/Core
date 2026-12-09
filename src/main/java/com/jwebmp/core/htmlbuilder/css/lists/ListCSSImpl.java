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
package com.jwebmp.core.htmlbuilder.css.lists;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.image.ImageCSSImpl;

/**
 * In HTML, there are two main types of lists:
 * <p>
 * unordered lists (ul) - the list items are marked with bullets ordered lists (ol) - the list items are marked with numbers or letters
 * <p>
 * The CSS list properties allow you to:
 * <p>
 * Set different list item markers for ordered lists Set different list item markers for unordered lists Set an image as the list item marker Add background colors to lists and
 * list items
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class ListCSSImpl extends CSSImplementationAdapter<ListCSS, ListCSSImpl>
        implements CSSImplementationClass<ListCSS, ListCSSImpl> {

    @CSSDetail(cssName = "list-style-image", cssVersion = CSSVersions.CSS21)
    private ImageCSSImpl listStyleImage;

    @CSSDetail(cssName = "list-style-position", cssVersion = CSSVersions.CSS21)
    private ListStylePosition listStylePosition;

    @CSSDetail(cssName = "list-style-type", cssVersion = CSSVersions.CSS21)
    private ListStyleType listStyleType;

    /**
     * Construct a new List
     */
    public ListCSSImpl() {
        // Nothing needed
    }

    /**
     * @return the configured image used as the list marker, or {@code null} when unset
     */
    public ImageCSSImpl getListStyleImage() {
        return listStyleImage;
    }

    /**
     * @param listStyleImage the image used as the list marker to store, or {@code null} to clear it
     */
    public void setListStyleImage(ImageCSSImpl listStyleImage) {
        this.listStyleImage = listStyleImage;
    }

    /**
     * @return the configured placement of the list marker, or {@code null} when unset
     */
    public ListStylePosition getListStylePosition() {
        return listStylePosition;
    }

    /**
     * @param listStylePosition the placement of the list marker to store, or {@code null} to clear it
     */
    public void setListStylePosition(ListStylePosition listStylePosition) {
        this.listStylePosition = listStylePosition;
    }

    /**
     * @return the configured list marker style, or {@code null} when unset
     */
    public ListStyleType getListStyleType() {
        return listStyleType;
    }

    /**
     * @param listStyleType the list marker style to store, or {@code null} to clear it
     */
    public void setListStyleType(ListStyleType listStyleType) {
        this.listStyleType = listStyleType;
    }
}
