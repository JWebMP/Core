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
