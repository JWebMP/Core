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
