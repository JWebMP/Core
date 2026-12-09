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
