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
import com.jwebmp.core.base.html.attributes.InputPasswordTypeAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;

/**
 * Renders an HTML {@code input type=password}. Accepts a single line of text with visually obscured
 * characters.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/input.html#password-state-(type=password)">HTML Living Standard</a>
 * @author GedMarc
 */
public class InputPasswordType<J extends InputPasswordType<J>> extends Input<InputPasswordTypeAttributes, J> {

    /**
     * Constructs a new button with the given text
     */
    public InputPasswordType() {
        super(InputTypes.Password);
    }
}
