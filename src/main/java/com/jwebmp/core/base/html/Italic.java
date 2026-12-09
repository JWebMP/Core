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
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.interfaces.IIcon;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code i} element. Marks text in a distinct voice or category, such as a technical term or an
 * idiom.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-i-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class Italic<J extends Italic<J>>
        extends Component<GlobalChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements NoNewLineBeforeClosingTag,
                NoNewLineForRawText,
                NoIDTag,
                ParagraphChildren,
                ListItemChildren,
                FormChildren,
                IIcon<IComponentHierarchyBase<?, ?>, J> {
    /**
     * Constructs a new paragraph child of Italic
     */
    public Italic() {
        this(null);
    }

    /**
     * *
     * Constructs a new italic section with the given text
     * <p>
     *
     * @param text
     */
    public Italic(String text) {
        super(ComponentTypes.Italic);
        setText(text);
    }

    /**
     * Returns the CSS class used by this icon component.
     *
     * @return an empty string because this icon uses the italic element
     */
    @Override
    public String getClassName() {
        return "";
    }

    /**
     * Returns the component rendered as the icon.
     *
     * @return this italic element
     */
    @Override
    public IComponentHierarchyBase<?, ?> getIconComponent() {
        return this;
    }
}
