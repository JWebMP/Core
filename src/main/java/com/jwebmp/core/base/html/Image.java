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
package com.jwebmp.core.base.html;

import com.google.common.base.Strings;
import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.ImageAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.FigureChildren;
import com.jwebmp.core.base.html.interfaces.children.ImageMapChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.children.NoChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code img} to embed an image. Use {@code src} for the resource URL and {@code alt}
 * for the text alternative. This element is void and has no child content.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/embedded-content.html#the-img-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Image<J extends Image<J>> extends Component<NoChildren, ImageAttributes, GlobalFeatures, GlobalEvents, J>
        implements ImageMapChildren, FigureChildren, GlobalChildren, ListItemChildren {
    /**
     * Construct a new Image
     */
    public Image() {
        this(null);
    }

    /**
     * Construct a new Image
     *
     * @param image
     */
    public Image(String image) {
        super(ComponentTypes.Image);
        setInlineClosingTag(true);
        addAttribute(ImageAttributes.Src, image);
    }

    @SuppressWarnings("unchecked")
    public J bind(String binding) {
        if (Strings.isNullOrEmpty(binding)) {
            removeAttribute("ng-src");
        } else addAttribute("ng-src", "{{" + binding + "}}");
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J bindAlt(String binding) {
        if (Strings.isNullOrEmpty(binding)) {
            removeAttribute("alt");
        } else addAttribute("alt", "{{" + binding + "}}");
        return (J) this;
    }

    @Override
    public int hashCode() {
        return 7;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Image)) {
            return false;
        }

        return getAttribute(ImageAttributes.Src).equals(((Image<?>) obj).getAttribute(ImageAttributes.Src));
    }
}
