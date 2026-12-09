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
