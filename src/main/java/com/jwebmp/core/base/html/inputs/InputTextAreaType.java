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
package com.jwebmp.core.base.html.inputs;

import com.jwebmp.core.base.html.Input;
import com.jwebmp.core.base.html.attributes.InputTextAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;

/**
 * Renders an HTML {@code textarea} through the input component API. Its initial value is the text content.
 * Use {@code rows} and {@code cols} to suggest the size.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-textarea-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class InputTextAreaType<J extends InputTextAreaType<J>> extends Input<InputTextAttributes, J>
        implements ParagraphChildren, FormChildren {
    /**
     * Constructs a search type input field
     */
    public InputTextAreaType() {
        super(InputTypes.TextArea);
        setTag("textarea");
        removeAttribute("type");
        setInlineClosingTag(false);
        setClosingTag(true);
    }

    /**
     * Sets the initial value through the element's text content.
     *
     * @param value the textarea content, with external plain text escaped for HTML, or {@code null} to clear it
     * @return this control
     */
    @Override
    public @org.jspecify.annotations.NonNull J setValue(String value) {
        return setText(value);
    }

    /**
     * @return the configured textarea content, or the empty string when unset
     */
    @Override
    public String getValue() {
        return java.util.Objects.toString(getText(), "");
    }
}
