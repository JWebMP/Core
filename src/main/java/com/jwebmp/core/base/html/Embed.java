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

import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.EmbedAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoClosingTag;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code embed} element. References external embedded content using attributes such as {@code
 * src} and {@code type}.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/iframe-embed-object.html#the-embed-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @since 2014/12/21
 */
public class Embed<J extends Embed<J>>
        extends Component<IComponentHierarchyBase<?, ?>, EmbedAttributes, GlobalFeatures, GlobalEvents, J>
        implements NoClosingTag {

    /**
     * Constructs an embedded content type with the media type and source specified
     *
     * @param source
     * @param mediaType
     */
    public Embed(String source, String mediaType) {
        super(ComponentTypes.Embed);
        addAttribute(EmbedAttributes.Src, source);
        addAttribute(EmbedAttributes.Type, mediaType);
    }
}
