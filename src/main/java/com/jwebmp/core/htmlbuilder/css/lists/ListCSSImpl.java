/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
