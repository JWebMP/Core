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
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.children.NoChildren;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import org.apache.commons.text.StringEscapeUtils;

/**
 * Renders an HTML {@code pre} element. Preserves whitespace used to structure the text, such as indentation in
 * source code.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-pre-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author mmagon
 * @version 1.0
 * @since 2014/06/12
 */
public class PreFormattedText<J extends PreFormattedText<J>>
        extends Component<NoChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements BodyChildren,
                NoNewLineForRawText,
                NoNewLineBeforeClosingTag,
                ParagraphChildren,
                FormChildren,
                ListItemChildren {
    /**
     * Creates a new Pre tag
     */
    public PreFormattedText() {
        this(null);
    }

    /**
     * Constructs a new Pre-formatted Text Object with the given text set as the raw text
     *
     * @param preFormattedText The text to load
     */
    public PreFormattedText(String preFormattedText) {
        super(ComponentTypes.PreFormatted);
        setText(preFormattedText);
    }
}
