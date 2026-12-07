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
import com.jwebmp.core.base.html.attributes.InputButtonTypeAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;

/**
 * Renders an HTML {@code input type=number}. Accepts numeric input. Use min, max and step for the
 * permissible range and increments.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/input.html#number-state-(type=number)">HTML Living Standard</a>
 * @author GedMarc
 */
public class InputNumberType<J extends InputNumberType<J>> extends Input<InputButtonTypeAttributes, J> {

    /**
     * Constructs a new instance of a button type
     */
    public InputNumberType() {
        this(null);
    }

    /**
     * Constructs a new button with the given text
     *
     * @param text
     */
    public InputNumberType(String text) {
        super(InputTypes.Number);
        addAttribute(InputButtonTypeAttributes.Value, text);
    }

    /**
     * Sets the numeric lower bound in both the {@code min} and {@code data-min} attributes.
     *
     * @param minimum the inclusive lower bound
     * @return this number input
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#attr-input-min">HTML min attribute</a>
     */
    @Override
    public @org.jspecify.annotations.NonNull J setMinimum(int minimum) {
        return super.setMinimum(minimum);
    }
}
