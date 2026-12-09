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
