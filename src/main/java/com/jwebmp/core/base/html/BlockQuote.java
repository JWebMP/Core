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
import com.jwebmp.core.base.html.attributes.BlockQuoteAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code blockquote} element. Contains an extended quotation. A {@code cite} URL can identify
 * the source.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-blockquote-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class BlockQuote<J extends BlockQuote<J>>
        extends Component<ParagraphChildren, BlockQuoteAttributes, GlobalFeatures, GlobalEvents, J> {

    /**
     * Constructs a new block quote with the given text
     *
     * @param text
     */
    public BlockQuote(String text) {
        this();
        setText(text);
    }

    /**
     * Constructs a new Block Quote Item
     */
    public BlockQuote() {
        super(ComponentTypes.BlockQuotes);
    }

    /**
     * Constructs a new block quote with the given text and footer
     *
     * @param text
     * @param footer
     */
    public BlockQuote(String text, String footer) {
        this();
        add(text);
        Span d = new Span();
        d.setTag("footer");
        d.setText(footer);
        add(d);
    }
}
