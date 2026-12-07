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
