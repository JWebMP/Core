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
import com.jwebmp.core.base.html.attributes.LabelAttributes;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code label} for a form control. Associate the label with a control by setting its ID
 * through {@link #setForInputComponent(Input)} or nesting a labelable control.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/forms.html#the-label-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Label<J extends Label<J>>
        extends Component<GlobalChildren, LabelAttributes, GlobalFeatures, GlobalEvents, J>
        implements ParagraphChildren, NoNewLineBeforeChildren, NoNewLineForRawText, NoNewLineBeforeClosingTag {
    /**
     * The component this is for
     */
    private Input<?, ?> forInputComponent;
    /**
     * The form this label is for
     */
    private Form<?> forFormComponent;

    /**
     * Constructs a new label
     */
    public Label() {
        this(null);
    }

    /**
     * Constructs a new label with the attribute set
     * <p>
     *
     * @param label
     */
    @SuppressWarnings("")
    public Label(String label) {
        super(ComponentTypes.Label);
        setLabel(label);
    }

    /**
     * Constructs a new label with the attribute set and the component specified
     * <p>
     *
     * @param label
     * @param forInputComponent
     */
    @SuppressWarnings("")
    public Label(String label, Input<?, ?> forInputComponent) {
        super(ComponentTypes.Label);
        setForInputComponent(forInputComponent);
        setLabel(label);
    }

    /**
     * @return the label's rendered text content, including any markup supplied as its text
     */
    public String getLabel() {
        return getText(0).toString();
    }

    /**
     * Sets the label's text content. {@link #setText(String)} also supports fluent configuration.
     *
     * @param label the content to render, or {@code null} to clear the text
     */
    public void setLabel(String label) {
        setText(label);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }

        Label<?> label = (Label<?>) o;

        if (getForInputComponent() != null
                ? !getForInputComponent().equals(label.getForInputComponent())
                : label.getForInputComponent() != null) {
            return false;
        }
        return getForFormComponent() != null
                ? getForFormComponent().equals(label.getForFormComponent())
                : label.getForFormComponent() == null;
    }

    /**
     * @return the associated input, or {@code null} when unset
     */
    public Input<?, ?> getForInputComponent() {
        return forInputComponent;
    }

    /**
     * Sets the HTML {@code for} attribute from the input's current ID.
     *
     * @param forInputComponent the input to label, or {@code null} to remove the association and attribute
     * @see <a href="https://html.spec.whatwg.org/multipage/forms.html#attr-label-for">HTML for attribute</a>
     */
    public void setForInputComponent(Input<?, ?> forInputComponent) {
        this.forInputComponent = forInputComponent;
        if (forInputComponent != null) {
            addAttribute(LabelAttributes.For, forInputComponent.getID());
        } else {
            removeAttribute(LabelAttributes.For);
        }
    }

    /**
     * @return the form assigned through the legacy form association API, or {@code null} when unset
     */
    public Form<?> getForFormComponent() {
        return forFormComponent;
    }

    /**
     * Records a form reference and mirrors its current ID in the legacy {@code form} attribute.
     * Use {@link #setForInputComponent(Input)} for the standard label-to-control association.
     *
     * @param forFormComponent the form to record, or {@code null} to remove the reference and attribute
     */
    public void setForFormComponent(Form<?> forFormComponent) {
        this.forFormComponent = forFormComponent;
        if (forFormComponent != null) {
            addAttribute(LabelAttributes.Form, forFormComponent.getID());
        } else {
            removeAttribute(LabelAttributes.Form);
        }
    }
}
