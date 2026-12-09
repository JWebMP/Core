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
