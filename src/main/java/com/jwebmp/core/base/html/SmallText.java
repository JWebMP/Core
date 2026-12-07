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
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.PhraseChildren;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code small} element. Marks side comments such as copyright, caveat, or legal text.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-small-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @version 1.0
 * @since Mar 1, 2015
 */
public class SmallText<J extends SmallText<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements ParagraphChildren, PhraseChildren {

    /**
     * Construct a new instance of the small text
     */
    public SmallText() {
        this(null);
    }

    /**
     * Specifies some small text
     *
     * @param text
     * 		The raw text for the small text
     */
    public SmallText(String text) {
        super(ComponentTypes.SmallText);
        setText(text);
    }
}
