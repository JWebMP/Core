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
