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
import com.jwebmp.core.base.html.attributes.HeaderTypes;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.*;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;

/**
 * Renders a heading whose rank is selected by {@link #getHeaderType()}. The heading text is its element content.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/sections.html#the-h1,-h2,-h3,-h4,-h5,-and-h6-elements">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @since forever
 */
public class HeaderText<J extends HeaderText<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements BodyChildren,
                HeaderGroupChildren,
                NoNewLineBeforeClosingTag,
                NoNewLineForRawText,
                FormChildren,
                ListItemChildren,
                ListChildren {
    private HeaderTypes headerType;

    /**
     * Constructs a new blank header of type H1
     */
    public HeaderText() {
        this(HeaderTypes.H1, "");
    }

    /**
     * Constructs a new header of specified type with the text
     *
     * @param headerType The type of header
     * @param text       The text for the header
     */
    public HeaderText(HeaderTypes headerType, String text) {
        super(headerType.name().toLowerCase(), headerType.getLinkedComponent());
        setText(text == null ? "" : text);
        this.headerType = headerType;
    }

    /**
     * Returns the current header text
     *
     * @return The header text
     */
    public String getHeaderText() {
        return getText(0).toString();
    }

    /**
     * Sets the text content of this heading.
     *
     * @param headerText the text to place inside the heading
     * @return this heading
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setHeaderText(String headerText) {
        setText(headerText);
        return (J) this;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + getHeaderType().hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HeaderText)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }

        HeaderText<?> that = (HeaderText<?>) o;

        return getHeaderType() == that.getHeaderType();
    }

    /**
     * Returns the current header type
     *
     * @return The header type
     */
    public HeaderTypes getHeaderType() {
        return headerType;
    }

    /**
     * Changes the heading rank, rendered tag and JWebMP component type together.
     *
     * @param headerType the heading rank to use
     * @return this heading
     * @throws NullPointerException if {@code headerType} is null
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setHeaderType(HeaderTypes headerType) {
        this.headerType = headerType;
        super.setTag(headerType.name());
        super.setComponentType(headerType.getLinkedComponent());
        return (J) this;
    }
}
