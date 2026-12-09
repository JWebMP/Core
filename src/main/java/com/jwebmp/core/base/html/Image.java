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
