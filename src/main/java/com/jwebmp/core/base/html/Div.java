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
