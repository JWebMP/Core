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

import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;
import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

/**
 * Renders an HTML {@code input} control. Its {@code type} controls the applicable attributes and
 * browser validation rules. Use the typed subclasses for specific input states.
 *
 * @param <A> the supported attribute enum
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/input.html#the-input-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class Input<A extends Enum<?> & AttributeDefinitions, J extends Input<A, J>>
        extends Component<IComponentHierarchyBase<?, ?>, A, GlobalFeatures, GlobalEvents, J>
        implements ParagraphChildren, FormChildren, ListItemChildren {
    /**
     * The input type of this input tag
     */
    private InputTypes inputType;

    /**
     * Constructs a blank instance of input - generally not recommended.
     */
    public Input() {
        this(null);
    }

    /**
     * Construct a new instance of the input type field
     * <p>
     *
     * @param inputType
     */
    public Input(InputTypes inputType) {
        super(ComponentTypes.Input);
        setRenderIDAttribute(true);
        if (inputType != null) {
            this.inputType = inputType;
            addAttribute(GlobalAttributes.Type, getInputType().name().toLowerCase());
            addAttribute(GlobalAttributes.Name, getID());
        }
        if (!getInlineClosingTag() && getPage().getHtmlVersion().name().startsWith("X") || !"select".equals(getTag())) {
            setInlineClosingTag(true);
        }
        setClosingTag(false);
    }

    @Override
    protected void preConfigure() {
        if (!isConfigured()) {
            if (getText() != null && !getText().isEmpty()) {
                setInlineClosingTag(false);
            }
        }
        super.preConfigure();
    }

    /**
     * @return the configured input type, or {@code null} when this component declares no type
     */
    public final InputTypes getInputType() {
        return inputType;
    }

    /**
     * Updates the component's input type and its HTML {@code type} attribute.
     *
     * @param inputType the input state to render
     * @return this input
     * @throws NullPointerException if {@code inputType} is {@code null}
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#states-of-the-type-attribute">HTML input states</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setInputType(InputTypes inputType) {
        this.inputType = inputType;
        addAttribute(GlobalAttributes.Type, inputType.toString());
        return (J) this;
    }

    /**
     * Sets the component identifier and uses that identifier as the input name.
     *
     * @param id the identifier to assign
     * @return this input
     */
    @Override
    @NotNull
    public @org.jspecify.annotations.NonNull J setID(String id) {
        setName(id);
        return super.setID(id);
    }

    /**
     * Sets the component name and both the HTML {@code name} and {@code id} attributes.
     *
     * @param name the submission name and rendered identifier
     * @return this input
     */
    @Override
    public @org.jspecify.annotations.NonNull J setName(String name) {
        addAttribute(GlobalAttributes.Name, name);
        addAttribute(GlobalAttributes.ID, name);
        // addAttribute("#" + name, "ngModel");
        return super.setName(name);
    }

    /**
     * @return the HTML submission name, or the empty string if unset
     */
    @NotNull
    @Override
    public String getName() {
        return getAttribute(GlobalAttributes.Name);
    }

    /**
     * Adds the boolean HTML {@code required} attribute.
     *
     * @return this input
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#attr-input-required">HTML required attribute</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setRequired() {
        addAttribute("required", StaticStrings.STRING_EMPTY);
        return (J) this;
    }

    /**
     * Writes the minimum text length to {@code minlength} and {@code data-minlength}.
     *
     * @param minLength the nonnegative minimum length for browser validation
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setMinimumLength(int minLength) {
        addAttribute("data-minlength", Integer.toString(minLength));
        addAttribute("minlength", Integer.toString(minLength));
        return (J) this;
    }

    /**
     * Writes the minimum numeric value to {@code min} and {@code data-min}.
     *
     * @param minimum the lower bound for an input type that supports numeric limits
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setMinimum(int minimum) {
        addAttribute("data-min", Integer.toString(minimum));
        addAttribute("min", Integer.toString(minimum));
        return (J) this;
    }

    /**
     * Writes the minimum numeric value to {@code min} and {@code data-min}.
     *
     * @param minimum the finite lower bound for an input type that supports numeric limits
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setMinimum(double minimum) {
        addAttribute("data-min", Double.toString(minimum));
        addAttribute("min", Double.toString(minimum));
        return (J) this;
    }

    /**
     * Writes the maximum text length to {@code maxlength} and {@code data-maxlength}.
     *
     * @param minLength the nonnegative maximum length for browser validation
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setMaximumLength(int minLength) {
        addAttribute("data-maxlength", Integer.toString(minLength));
        addAttribute("maxlength", Integer.toString(minLength));
        return (J) this;
    }

    /**
     * Writes the maximum numeric value to {@code max} and {@code data-max}.
     *
     * @param max the upper bound for an input type that supports numeric limits
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setMaximum(int max) {
        addAttribute("data-max", Integer.toString(max));
        addAttribute("max", Integer.toString(max));
        return (J) this;
    }

    /**
     * Writes the maximum numeric value to {@code max} and {@code data-max}.
     *
     * @param max the finite upper bound for an input type that supports numeric limits
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setMaximum(double max) {
        addAttribute("data-max", Double.toString(max));
        addAttribute("max", Double.toString(max));
        return (J) this;
    }

    /**
     * Sets the hint shown by supported controls while empty.
     *
     * @param placeholder the placeholder attribute value
     * @return this input
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#attr-input-placeholder">HTML placeholder attribute</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setPlaceholder(String placeholder) {
        addAttribute("placeholder", placeholder);
        return (J) this;
    }

    /**
     * Sets the HTML {@code value} attribute.
     *
     * @param value the initial or submission value, depending on the input type
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setValue(String value) {
        addAttribute("value", value);
        return (J) this;
    }

    /**
     * @return the stored HTML {@code value} attribute, or the empty string if unset
     */
    public String getValue() {
        return getAttribute("value");
    }

    /**
     * Sets the HTML {@code pattern} attribute used by supported controls for browser validation.
     *
     * @param pattern the browser regular expression
     * @param raw {@code true} to write the attribute directly, {@code false} to call {@link #setPattern(String)}
     * @return this input
     * @see <a href="https://html.spec.whatwg.org/multipage/input.html#attr-input-pattern">HTML pattern attribute</a>
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setPattern(String pattern, boolean raw) {
        if (raw) {
            addAttribute("pattern", pattern);
        } else {
            setPattern(pattern);
        }
        return (J) this;
    }

    /**
     * Sets the HTML {@code pattern} attribute.
     *
     * @param angularPatternName the browser regular expression to write
     * @return this input
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setPattern(String angularPatternName) {
        addAttribute("pattern", angularPatternName);
        return (J) this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Input)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        Input<?, ?> input = (Input<?, ?>) o;
        return getInputType() == input.getInputType();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getInputType());
    }
}
