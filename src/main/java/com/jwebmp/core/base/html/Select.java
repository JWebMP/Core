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
package com.jwebmp.core.base.html;

import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.inputs.InputSelectType;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.SelectChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code select} form control with options and optional groups. Use {@link #setMultiple(boolean)}
 * to control multi-selection.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-select-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Select<J extends Select<J>> extends InputSelectType<J> implements GlobalChildren {
    /**
     * Constructs a new Select object
     */
    public Select() {
        // super(ComponentTypes.Select);
    }

    /**
     * Adds a new option to the list that is currently selected.
     * <p>
     * No single selection checks are performed, thats up to you
     *
     * @param optionName
     * 		The name to display
     * @param optionValue
     * 		The value to show
     *
     * @return This object
     */
    public J addOption(String optionName, String optionValue) {
        return addOption(optionName, optionValue, false);
    }

    /**
     * Adds a new option to the list with a selected class.
     * <p>
     * No single selection checks are performed, thats up to you
     *
     * @param optionName
     * 		The name to display
     * @param optionValue
     * 		The value to show
     * @param selected
     * 		If the selected class is added
     *
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J addOption(String optionName, String optionValue, boolean selected) {
        Option<?> option = new Option<>();
        option.setLabel(optionName);
        option.setValue(optionValue);
        if (selected) {
            option.addClass("selected");
        }
        add(option);
        return (J) this;
    }
}
