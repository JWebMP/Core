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
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.DetailsChildren;
import com.jwebmp.core.base.html.interfaces.children.NoChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code summary} element. Supplies the caption or interactive heading of an enclosing details
 * element.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/interactive-elements.html#the-summary-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @version 1.0
 * @since Mar 1, 2015
 */
public class Summary<J extends Summary<J>> extends Component<NoChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements DetailsChildren, NoNewLineBeforeClosingTag, NoNewLineForRawText {
    /**
     * Constructs a new instance of summary
     */
    public Summary() {
        this(null);
    }

    /**
     * @param text
     * 		The raw text
     */
    public Summary(String text) {
        super(ComponentTypes.Summary);
        setText(text);
    }
}
