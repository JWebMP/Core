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
