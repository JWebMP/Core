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
import com.jwebmp.core.base.html.Option;
import com.jwebmp.core.base.html.attributes.InputButtonTypeAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;

import jakarta.validation.constraints.NotNull;

/**
 * Base component for an HTML {@code select} control. {@link #addOption(String, String)} inserts an option
 * and {@link #setMultiple(boolean)} controls the {@code multiple} attribute.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-select-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class InputSelectType<J extends InputSelectType<J>> extends Input<InputButtonTypeAttributes, J> {

    private boolean multiple;

    /**
     * Constructs a new instance of a button type
     */
    public InputSelectType() {
        this(null);
    }

    /**
     * Constructs a new button with the given text
     *
     * @param text
     */
    public InputSelectType(String text) {
        super(InputTypes.Select);
        setTag("select");
        setText(text);
        removeAttribute("type");
        setInlineClosingTag(false);
        setClosingTag(true);
    }

    /**
     * Adds a select option
     *
     * @param label
     * @param value
     *
     * @return
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J addOption(String label, String value) {
        Option<?> option = new Option<>(value);
        option.setLabel(label);
        add(option);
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

    /**
     * @return whether multiple selection is enabled through {@link #setMultiple(boolean)}, false by default
     */
    public boolean isMultiple() {
        return multiple;
    }

    /**
     * Adds or removes the boolean HTML {@code multiple} attribute.
     *
     * @param multiple {@code true} to allow more than one selection
     * @return this control
     * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#attr-select-multiple">HTML multiple attribute</a>
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setMultiple(boolean multiple) {
        this.multiple = multiple;
        if (multiple) {
            addAttribute("multiple", "");
        } else {
            removeAttribute("multiple");
        }
        return (J) this;
    }
}
