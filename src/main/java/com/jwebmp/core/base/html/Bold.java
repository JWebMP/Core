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
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code b} element. Draws attention to text without assigning it additional importance.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-b-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class Bold<J extends Bold<J>> extends Component<GlobalChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements ParagraphChildren, NoNewLineBeforeClosingTag, NoNewLineForRawText, NoIDTag {
    /**
     * Constructs a bold section of text
     */
    public Bold() {
        this("");
        setTiny(true);
    }

    /**
     * Specifies the text as bold
     *
     * @param text
     */
    public Bold(String text) {
        super(ComponentTypes.Bold);
        setText(text);
    }
}
