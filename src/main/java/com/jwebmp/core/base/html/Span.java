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
import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.jwebmp.core.base.html.interfaces.ContainerType;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.*;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code span} element. Provides an inline grouping without additional semantics. Use global
 * attributes such as {@code class} or {@code lang} as needed.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-span-element">HTML Living Standard</a>
 * @param <C> the supported child component type
 * @param <A> the supported attribute type
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @since forever
 */
public class Span<C extends GlobalChildren, A extends Enum<?> & AttributeDefinitions, J extends Span<C, A, J>>
        extends Component<C, A, GlobalFeatures, GlobalEvents, J>
        implements BodyChildren,
                MapChildren,
                AreaChildren,
                ContainerType,
                ParagraphChildren,
                ListItemChildren,
                FormChildren {
    /**
     * Constructs a new instance of a Span item
     */
    public Span() {
        super(ComponentTypes.Span);
    }

    /**
     * Constructs a new span with the given text
     *
     * @param text
     */
    public Span(String text) {
        super(ComponentTypes.Span);
        setText(text);
    }
}
