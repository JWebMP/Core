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

import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code div} element. Groups flow content using the general-purpose {@link Div} element with
 * predefined type parameters.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-div-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 */
public class DivSimple<J extends DivSimple<J>>
        extends Div<GlobalChildren, NoAttributes, GlobalFeatures, GlobalEvents, J> {
    /**
     * Constructs a new simple div
     */
    public DivSimple() {
        // Quick consutructor
    }

    /**
     * Constructs a new simple div
     *
     * @param myComponent
     */
    public DivSimple(ComponentTypes myComponent) {
        super(myComponent);
    }

    /**
     * Constructs a new simple div with the given text
     *
     * @param text
     * 		Raw text to apply
     */
    public DivSimple(String text) {
        super(text);
    }
}
