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
import com.jwebmp.core.base.html.attributes.AbbreviationAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.AbbreviationChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code abbr} element. Marks an abbreviation. If present, the {@code title} attribute gives its
 * expansion.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-abbr-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @since Forever
 */
public class Abbreviation<J extends Abbreviation<J>>
        extends Component<AbbreviationChildren, AbbreviationAttributes, GlobalFeatures, GlobalEvents, J>
        implements NoNewLineBeforeClosingTag, NoNewLineForRawText {
    /**
     * Constructs a new Abbreviation Tag
     */
    public Abbreviation() {
        super(ComponentTypes.Abbreviation.getComponentTag(), ComponentTypes.Abbreviation);
    }
}
