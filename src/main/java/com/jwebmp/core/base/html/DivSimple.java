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
