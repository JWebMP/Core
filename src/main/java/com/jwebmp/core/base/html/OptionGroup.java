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
import com.jwebmp.core.base.html.attributes.OptionGroupAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.children.SelectChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code optgroup} that groups options in a select control. Use the {@code label} attribute
 * to name the group.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-optgroup-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class OptionGroup<J extends OptionGroup<J>>
        extends Component<SelectChildren, OptionGroupAttributes, GlobalFeatures, GlobalEvents, J>
        implements SelectChildren, NoIDTag, NoNewLineBeforeClosingTag {
    /**
     * Constructs a new OptionGroup for select Children
     */
    public OptionGroup() {
        this(null);
    }

    /**
     * Constructs a new OptionGroup for select Children
     *
     * @param label
     * 		The displayed label of this option group
     */
    public OptionGroup(String label) {
        super(ComponentTypes.OptionGroup);
        addAttribute(OptionGroupAttributes.Label, label);
    }

    /**
     * Returns the explicit label assigned to the option group.
     *
     * @return the group label, or an empty string when it is absent or empty
     */
    public String getLabel() {
        return getAttribute(OptionGroupAttributes.Label);
    }

    /**
     * Sets the option group's label attribute.
     *
     * @param label the display label for the group
     * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#attr-optgroup-label">HTML optgroup
     *     label</a>
     */
    public void setLabel(String label) {
        addAttribute(OptionGroupAttributes.Label, label);
    }
}
