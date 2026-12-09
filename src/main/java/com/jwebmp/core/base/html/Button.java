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
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code button} with phrasing content as its label. Set the {@code type} attribute
 * to choose the action, such as ordinary activation, form submission, or form reset.
 *
 * @param <C> the supported child component type
 * @param <A> the supported attribute enum
 * @param <F> the supported feature type
 * @param <E> the supported event type
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-button-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Button<
                C extends GlobalChildren,
                A extends Enum<?> & AttributeDefinitions,
                F extends GlobalFeatures,
                E extends GlobalEvents,
                J extends Button<C, A, F, E, J>>
        extends Component<C, A, F, E, J> implements ListItemChildren, FormChildren, BodyChildren {
    /**
     * Constructs a new button object with no text
     */
    public Button() {
        this("");
    }

    /**
     * Constructs a new button object with the given text
     * <p>
     *
     * @param text The text to show on the button
     */
    public Button(String text) {
        super(ComponentTypes.Button);
        addAttribute("type", "button");
        setText(text);
    }
}
