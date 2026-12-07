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
package com.jwebmp.core.base;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import com.jwebmp.core.base.interfaces.IComponentBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.core.utilities.GUIDGenerator;
import jakarta.validation.constraints.NotNull;
import lombok.extern.java.Log;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 * Defines the raw necessities for a component to exist
 *
 * @param <J> Component output for cloning. Always make it this class to make life easy
 * @author GedMarc
 * @since 22 Apr 2016
 */
@SuppressWarnings({"MissingClassJavaDoc", "LombokGetterMayBeUsed"})
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Log
public class ComponentBase<J extends ComponentBase<J>> implements IComponentBase<J> {
    /**
     * The ID of the component rendering for
     */
    private String id;

    /**
     * The enumeration component type associated with this class to escape the use of "instance of" statements. performance thing
     */
    private ComponentTypes componentType;

    /**
     * Any raw text that should be built into this component. Rendered before children
     */
    private String text;
    /**
     * Specifies if this component should render as small as possible
     */
    private boolean tiny;
    /**
     * Whether this component has been configured or not
     */
    private boolean configured;
    /**
     * Initialized flag
     */
    private boolean initialized;
    /**
     * Sets if this component should be sent on the next call back
     */
    private boolean touched;

    /**
     * If the render/preconfigure started from this component
     */
    private boolean startOfRender;

    /**
     * A set of properties for this component
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> properties;

    /**
     * Constructs a new Component Shell
     *
     * @param componentType
     */
    public ComponentBase(@NotNull ComponentTypes componentType) {
        this.componentType = componentType;
        // direct access, don't enable id tag generation
        this.id = GUIDGenerator.generateGuid();
    }

    /**
     * Returns an Attribute Base interface of this component
     *
     * @return
     */
    @NotNull
    @SuppressWarnings("unused")
    public IComponentBase<J> asBase() {
        return this;
    }

    /**
     * Clones this component and assigns a new ID
     * <p>
     *
     * @return The cloned component
     */
    @Override
    @SuppressWarnings("unchecked")
    public J cloneComponent() {
        J component = null;
        try {
            component = (J) clone();
            component.setID(GUIDGenerator.generateGuid());
        } catch (CloneNotSupportedException ex) {
            ComponentBase.log.log(Level.SEVERE, "Cloning Error in Shell", ex);
        }
        return component;
    }

    /**
     * Returns the stored ID, generating and storing one when it is null.
     *
     * @return the component ID
     */
    @Override
    @NotNull
    public String getID() {
        if (id == null) {
            generateID();
        }
        return id;
    }

    /**
     * Generates and places a new ID on this component
     *
     * @return
     */
    @SuppressWarnings("unchecked")
    public J generateID() {
        id = GUIDGenerator.generateGuid();
        return (J) this;
    }

    /**
     * @param jQueryHolder unused selector overload argument
     * @return the currently stored ID prefixed with {@code #}, including {@code #null} when the stored ID is null
     */
    @Override
    @NotNull
    public String getID(boolean jQueryHolder) {
        return StaticStrings.STRING_HASH + id;
    }

    /**
     * @return a jQuery selector expression for the component ID, ending with a dot for chaining
     */
    @Override
    @NotNull
    public String getJQueryID() {
        return "$(\"" + getID(true) + "\").";
    }

    /**
     * @return the rendering newline, or the empty string when compact rendering is enabled
     */
    @Override
    @NotNull
    public String getNewLine() {
        if (!isTiny()) {
            return StaticStrings.STRING_NEWLINE_TEXT;
        } else {
            return StaticStrings.STRING_EMPTY;
        }
    }

    /**
     * @return the live map of user-defined properties, initialized to an empty mutable map when unset
     */
    @Override
    @NotNull
    public Map<String, Object> getProperties() {
        if (properties == null) {
            properties = new HashMap<>();
        }
        return properties;
    }

    /**
     * @param tabCounts unused indentation argument in this implementation
     * @return a new builder containing the raw text, or an empty builder when unset
     */
    @Override
    @NotNull
    public StringBuilder getText(int tabCounts) {
        StringBuilder sb = new StringBuilder();
        getText(sb);
        return sb;
    }

    /**
     * Appends the text used as raw text outside the tags to the incoming StringBuilder
     * <p>
     *
     * @param sb The StringBuilder to append to
     *           <p>
     * @return The current set Raw Text
     */
    @NotNull
    protected StringBuilder getText(StringBuilder sb) {
        if (text == null) {
            return new StringBuilder();
        } else {
            sb.append(text);
            return sb;
        }
    }

    /**
     * @return whether the component has been marked configured
     */
    @Override
    public boolean isConfigured() {
        return configured;
    }

    /**
     * @param configured whether to mark the component configured
     * @return this component
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setConfigured(boolean configured) {
        this.configured = configured;
        return (J) this;
    }

    /**
     * @return whether compact HTML rendering is enabled
     */
    @Override
    public boolean isTiny() {
        return tiny;
    }

    /**
     * @param tiny whether to emit compact HTML
     * @return this component
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setTiny(boolean tiny) {
        this.tiny = tiny;
        return (J) this;
    }

    /**
     * @return whether the component is marked for an AJAX refresh
     */
    @Override
    public boolean isTouched() {
        return touched;
    }

    /**
     * @param touched whether to mark the component for an AJAX refresh
     * @return this component
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setTouched(boolean touched) {
        this.touched = touched;
        return (J) this;
    }

    /**
     * Run-Once on creation Executes a piece of code before running any rendering. Call super after your changes Marks the component as
     * configured
     */
    protected void preConfigure() {
        if (!isInitialized()) {
            init();
        }
        setConfigured(true);
    }

    /**
     * @param properties the map to store by reference, or {@code null} to reset it
     * @return this component
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setProperties(Map<String, Object> properties) {
        this.properties = properties;
        return (J) this;
    }

    /**
     * @param text the raw text to render before child components, or {@code null} to clear it
     * @return this component
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setText(String text) {
        this.text = text;
        return (J) this;
    }

    /**
     * @param id the component ID, or {@code null} to regenerate it on the next call to {@link #getID()}
     * @return this component
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setID(String id) {
        this.id = id;
        return (J) this;
    }

    /**
     * Default HashCode over-ride
     *
     * @return
     */
    @Override
    public int hashCode() {
        return getID().hashCode();
    }

    /**
     * Default equals for a component
     *
     * @param obj The incoming object
     * @return True if the ID, Type and Text are the same
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        ComponentBase<?> other = (ComponentBase<?>) obj;
        return other.getID().equals(getID());
    }

    /**
     * Renders the component as a JSON Object
     *
     * @return
     */
    @Override
    public String toString() {
        return getComponentType() + " - " + getID();
    }

    /**
     * Renders the component as a JSON Object
     *
     * @return
     */
    public String toJson() {
        if (!isConfigured()) {
            // init();
            preConfigure();
        }
        return new JavaScriptPart<>().objectAsString(this);
    }

    /**
     * Runs before anything Can be used as constructor intializations.
     */
    protected void init() {
        setInitialized(true);
    }

    /**
     * @return the stored raw text, or {@code null} if unset
     */
    public String getText() {
        return text;
    }

    /**
     * @param text the builder whose current string content is copied
     * @return this component
     * @throws NullPointerException if text is null
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setText(StringBuilder text) {
        this.text = text.toString();
        return (J) this;
    }

    /**
     * @return the component type used by the framework
     */
    @NotNull
    @Override
    public ComponentTypes getComponentType() {
        return componentType;
    }

    /**
     * @param componentType the framework component type to record
     * @return this component
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setComponentType(ComponentTypes componentType) {
        this.componentType = componentType;
        return (J) this;
    }

    /**
     * @return whether the component's initialization flag has been set, false by default
     */
    public boolean isInitialized() {
        return initialized;
    }

    /**
     * @param initialized the value of the initialization flag checked before running initialization
     * @return this component
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setInitialized(boolean initialized) {
        this.initialized = initialized;
        return (J) this;
    }

    /**
     * For JSON Reconstruction
     *
     * @return
     */
    @JsonProperty("componentClass")
    @SuppressWarnings("unused")
    protected String getComponentClass() {
        return getClass().getCanonicalName();
    }

    /**
     * If the component has a property attached
     *
     * @param propertyName
     * @return
     */
    public boolean hasProperty(String propertyName) {
        return getProperties().containsKey(propertyName);
    }

    /**
     * @param propertyName the key of a non-null property
     * @return the result of converting the property value to a string
     * @throws NullPointerException if there is no non-null value for the key
     */
    @NotNull
    public String getProperty(String propertyName) {
        return getProperties().get(propertyName).toString();
    }

    /**
     * @return a class identifier for events, with package separators normally replaced by underscores
     */
    @NotNull
    public String getClassCanonicalName() {
        try {
            if (getClass().getCanonicalName() != null) {
                return getClass().getCanonicalName().replace(StaticStrings.CHAR_DOT, StaticStrings.CHAR_UNDERSCORE);
            }
            return getClass().getName().replace(StaticStrings.CHAR_DOT, StaticStrings.CHAR_UNDERSCORE);
        } catch (NullPointerException npe) {
            ComponentBase.log.log(Level.FINE, "Null Pointer in getting canonical name", npe);
            return getClass().getTypeName();
        }
    }

    /**
     * Destroys this instance
     */
    public void destroy() {
        getProperties().clear();
        setProperties(null);
    }

    /**
     * @return whether the renderer has marked this component as a rendering entry point
     */
    @Override
    public boolean isStartOfRender() {
        return startOfRender;
    }

    /**
     * @param startOfRender whether to mark this component as a rendering entry point
     * @return this component
     */
    @Override
    public @org.jspecify.annotations.NonNull J setStartOfRender(boolean startOfRender) {
        this.startOfRender = startOfRender;
        return (J) this;
    }
}
