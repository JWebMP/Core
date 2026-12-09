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
import com.jwebmp.core.base.html.attributes.InputRadioTypeAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;
import com.jwebmp.core.base.html.interfaces.InputChoiceType;

import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML {@code input type=radio}. Offers one choice in a group. The name groups related controls
 * and the checked attribute supplies the initial selection.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/input.html#radio-button-state-(type=radio)">HTML Living Standard</a>
 * @author GedMarc
 */
public class InputRadioType<J extends InputRadioType<J>> extends Input<InputRadioTypeAttributes, J>
        implements InputChoiceType<J> {

    /**
     * Constructs a new check box
     */
    public InputRadioType() {
        super(InputTypes.Radio);
    }

    /**
     * Sets the initial checked state by adding or removing the {@code checked} attribute.
     *
     * @param checked {@code true} to add the attribute or {@code false} to remove it
     * @return this radio input
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#attr-input-checked">HTML checked
     *     attribute</a>
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setChecked(boolean checked) {
        if (checked) {
            addAttribute(InputRadioTypeAttributes.Checked, "");
        } else {
            removeAttribute(InputRadioTypeAttributes.Checked);
        }
        return (J) this;
    }

    /**
     * Sets the {@code name} attribute used by the browser to group radio buttons.
     *
     * @param groupName the shared name of buttons in this group
     * @return this radio input
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#radio-button-group">HTML radio button
     *     group</a>
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setGroup(String groupName) {
        addAttribute("name", groupName);
        return (J) this;
    }
}
