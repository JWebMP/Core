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
import com.jwebmp.core.base.html.attributes.ParagraphAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.*;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.utilities.TextUtilities;
import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML {@code p} element containing phrasing content.
 * Use CSS to control spacing and alignment. The text constructor and inherited
 * text setter accept HTML. Escape plain text from external sources with
 * {@link com.jwebmp.core.utilities.EscapeChars#forHTML(String)} before passing it in.
 *
 * @param <J> the concrete paragraph type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-p-element">HTML paragraph element</a>
 * @author GedMarc
 * @version 1.0
 * @since forever, 2008 or 2007 sometime I think - will need to check on the original version named "radio on live".
 */
public class Paragraph<J extends Paragraph<J>>
        extends Component<ParagraphChildren, ParagraphAttributes, GlobalFeatures, GlobalEvents, J>
        implements BodyChildren,
                NoNewLineForRawText,
                ParagraphChildren,
                DetailsChildren,
                FormChildren,
                ListItemChildren,
                ListChildren,
                HeadChildren {

    /**
     * Sets if this paragraph must render the text directly without a tag
     */
    private boolean textOnly;

    /**
     * Creates an empty paragraph.
     */
    public Paragraph() {
        this("");
    }

    /**
     * Creates a paragraph with the supplied HTML content.
     *
     * @param text the content to render inside the paragraph
     */
    public Paragraph(String text) {
        super("p", ComponentTypes.Paragraph);
        setText(text);
    }

    @Override
    @NotNull
    protected StringBuilder renderHTML(int tabCount) {
        if (isTextOnly()) {
            return TextUtilities.getTabString(tabCount).append(getText(tabCount));
        } else {
            return super.renderHTML(tabCount);
        }
    }

    /**
     * Returns whether rendering emits the text directly.
     *
     * @return {@code true} when rendering omits the paragraph tag
     */
    public boolean isTextOnly() {
        return textOnly;
    }

    /**
     * Controls whether rendering emits just the text or the paragraph element.
     *
     * @param textOnly {@code true} to render the text directly
     * @return this paragraph
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setTextOnly(boolean textOnly) {
        this.textOnly = textOnly;
        return (J) this;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }
}
