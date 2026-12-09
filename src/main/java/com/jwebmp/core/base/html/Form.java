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
import com.jwebmp.core.base.html.attributes.FormAttributes;
import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML {@code form} that groups controls for submission. Use {@code action} and
 * {@code method} to configure submission and {@link #setNoValidate(boolean)} to control browser validation.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/forms.html#the-form-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Form<J extends Form<J>> extends Component<FormChildren, FormAttributes, GlobalFeatures, GlobalEvents, J>
        implements ListItemChildren {

    /**
     * The label of this form
     */
    private Label label;

    /**
     * Constructs a new form
     */
    public Form() {
        super(ComponentTypes.Form);
        setRenderIDAttribute(true);
    }

    @Override
    protected StringBuilder renderBeforeTag() {
        if (label != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(super.renderBeforeTag());
            sb.append(label.toString(true));
            return sb;
        } else {
            return super.renderBeforeTag();
        }
    }

    /**
     * @return the label rendered immediately before the form, or {@code null} if unset
     */
    public Label getLabel() {
        return label;
    }

    /**
     * @param label the label to render immediately before the form, or {@code null} to clear it
     * @return this form
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setLabel(Label label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Adds or removes the boolean HTML {@code novalidate} attribute.
     *
     * @param noValidate {@code true} to bypass browser constraint validation on submission
     * @return this form
     * @see <a href="https://html.spec.whatwg.org/multipage/forms.html#attr-form-novalidate">HTML novalidate attribute</a>
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setNoValidate(boolean noValidate) {
        if (noValidate) {
            addAttribute(FormAttributes.NoValidate, StaticStrings.STRING_EMPTY);
        } else {
            removeAttribute(FormAttributes.NoValidate);
        }
        return (J) this;
    }

    /**
     * Sets both the rendered identifier and the form name.
     *
     * @param id the identifier to assign
     * @return this form
     */
    @NotNull
    @Override
    public @org.jspecify.annotations.NonNull J setID(String id) {
        setName(id);
        return super.setID(id);
    }

    /**
     * @return the HTML form name, or the empty string if unset
     */
    @NotNull
    @Override
    public String getName() {
        return getAttribute(GlobalAttributes.Name);
    }

    /**
     * Sets the HTML {@code name} attribute and the component name.
     *
     * @param name the form name
     * @return this form
     */
    @NotNull
    @Override
    public @org.jspecify.annotations.NonNull J setName(@NotNull String name) {
        addAttribute("name", name);
        return super.setName(name);
    }
}
