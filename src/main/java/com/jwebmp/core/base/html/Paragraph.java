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
