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
import com.jwebmp.core.base.html.attributes.OptionAttributes;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.children.DataListChildren;
import com.jwebmp.core.base.html.interfaces.children.SelectChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code option} in a selection or suggestion list. The text describes the option and
 * {@code value} supplies its submission value.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-option-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Option<J extends Option<J>> extends Component<GlobalChildren, OptionAttributes, NoFeatures, NoEvents, J>
        implements DataListChildren, SelectChildren, NoNewLineBeforeClosingTag, NoNewLineForRawText, DisplayObjectType {
    /**
     * Constructs a new Option tag
     * <p>
     */
    public Option() {
        this(null);
    }

    /**
     * Constructs a new Option tag
     * <p>
     *
     * @param optionValue
     */
    public Option(String optionValue) {
        super(ComponentTypes.Option);
        setInlineClosingTag(false);
        addAttribute(OptionAttributes.Value, optionValue);
        addAttribute(OptionAttributes.Label, optionValue);
        setText(optionValue);
    }

    /**
     * Returns the option's explicit label attribute.
     *
     * @return the configured label, or an empty string when it is absent or empty
     */
    public String getLabel() {
        return getAttribute(OptionAttributes.Label);
    }

    /**
     * Sets the option's explicit label attribute.
     *
     * @param label the display label to assign
     * @return this option
     * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#attr-option-label">HTML option
     *     label</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setLabel(String label) {
        addAttribute(OptionAttributes.Label, label);
        return (J) this;
    }

    /**
     * Returns the option's explicit value attribute.
     *
     * @return the configured value, or an empty string when it is absent or empty
     */
    public String getValue() {
        return getAttribute(OptionAttributes.Value);
    }

    /**
     * Sets the option's value attribute used for submission.
     *
     * @param value the value to associate with the option
     * @return this option
     * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#attr-option-value">HTML option
     *     value</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setValue(String value) {
        addAttribute(OptionAttributes.Value, value);
        return (J) this;
    }
}
