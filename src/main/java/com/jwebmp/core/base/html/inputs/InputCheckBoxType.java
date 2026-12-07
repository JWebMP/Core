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
import com.jwebmp.core.base.html.attributes.InputCheckBoxTypeAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;
import com.jwebmp.core.base.html.interfaces.InputChoiceType;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML {@code input type=checkbox}. Offers an independent on/off choice. The checked attribute
 * supplies its initial state.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/input.html#checkbox-state-(type=checkbox)">HTML Living Standard</a>
 * @author GedMarc
 */
public class InputCheckBoxType<J extends InputCheckBoxType<J>> extends Input<InputCheckBoxTypeAttributes, J>
        implements InputChoiceType<J> {

    /**
     * Constructs a new check box
     */
    public InputCheckBoxType() {
        super(InputTypes.Checkbox);
    }

    /**
     * Sets the initial checked state by adding or removing the {@code checked} attribute.
     *
     * @param checked {@code true} to add the attribute or {@code false} to remove it
     * @return this checkbox
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#attr-input-checked">HTML checked
     *     attribute</a>
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setChecked(boolean checked) {
        if (checked) {
            addAttribute(InputCheckBoxTypeAttributes.Checked.toString(), StaticStrings.STRING_EMPTY);
        } else {
            getAttributes().remove(InputCheckBoxTypeAttributes.Checked.toString());
        }
        return (J) this;
    }
}
