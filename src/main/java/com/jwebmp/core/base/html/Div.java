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
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.LayoutHandler;
import com.jwebmp.core.base.html.interfaces.children.*;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code div} element. Groups flow content without additional semantics. Use a more specific
 * element when one matches the content.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-div-element">HTML Living Standard</a>
 * @param <C> the supported child component type
 * @param <A> the supported attribute type
 * @param <F> the supported feature type
 * @param <E> the supported event type
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class Div<
                C extends GlobalChildren,
                A extends Enum<?> & AttributeDefinitions,
                F extends GlobalFeatures,
                E extends GlobalEvents,
                J extends Div<C, A, F, E, J>>
        extends Component<C, A, F, E, J>
        implements BodyChildren, ImageMapChildren, AreaChildren, LayoutHandler, ListItemChildren, FormChildren {

    /**
     * Constructs a new Div Object
     */
    public Div() {
        super(ComponentTypes.Div);
    }

    /**
     * Use a different tag for this div
     * <p>
     *
     * @param myComponent
     */
    public Div(ComponentTypes myComponent) {
        super(myComponent);
    }

    /**
     * Div with in-line text
     *
     * @param text
     */
    public Div(String text) {
        super(ComponentTypes.Div);
        setText(text);
    }
}
