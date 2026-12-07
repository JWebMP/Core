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
import com.jwebmp.core.base.html.attributes.BiDirectionalOverrideAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.BiDirectionalOverrideChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code bdo} element. Overrides the directionality of its text. Set {@code dir} to {@code ltr}
 * or {@code rtl}.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-bdo-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class BiDirectionalOverride<J extends BiDirectionalOverride<J>>
        extends Component<
                BiDirectionalOverrideChildren, BiDirectionalOverrideAttributes, GlobalFeatures, GlobalEvents, J>
        implements NoNewLineBeforeClosingTag, NoNewLineForRawText, NoIDTag {

    /**
     * Constructs a bold section of text
     */
    public BiDirectionalOverride() {
        this(null);
    }

    /**
     * Specifies the text as bold
     * <p>
     *
     * @param text
     */
    public BiDirectionalOverride(String text) {
        super(ComponentTypes.BiDirectionalOverride.getComponentTag(), ComponentTypes.BiDirectionalOverride);
        setText(text);
    }
}
