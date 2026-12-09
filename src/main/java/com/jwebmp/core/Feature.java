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
package com.jwebmp.core;

import com.jwebmp.core.base.ComponentFeatureBase;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.base.servlets.interfaces.IFeature;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

/**
 * Container Class for Features. Splits from the hierarchy
 *
 * @param <O> Any options associated with this feature
 * @param <J> This Class
 * @author GedMarc
 * @since 23 Apr 2016
 */
@SuppressWarnings("MissingClassJavaDoc")
public abstract class Feature<F extends GlobalFeatures, O extends JavaScriptPart<?>, J extends Feature<F, O, J>>
        extends ComponentFeatureBase<F, J> implements GlobalFeatures, IFeature<F, J> {
    /**
     * The options object associated with this feature
     */
    private O options;

    /**
     * Constructs a feature that can be used with all components, but the name is fixed, so only the first one will ever exist....
     * Don't use this
     */
    public Feature() {
        this("No Name Feature");
    }

    /**
     * Constructs a feature that can be used with all components
     *
     * @param name The unique name of the feature
     */
    public Feature(String name) {
        super(ComponentTypes.Feature);
        setName(name);
    }

    /**
     * Constructs a feature that can be used with all components
     *
     * @param name      The unique name and component for the feature
     * @param component The given component
     */
    public Feature(String name, IComponentHierarchyBase<?, ?> component) {
        super(ComponentTypes.Feature);
        setName(name);
        super.setComponent(component);
    }

    /**
     * Adds a query to builder
     *
     * @param query Adds a query as a string builder
     * @return Always this class
     */
    public J addQuery(String query) {
        StringBuilder sb = new StringBuilder(query);
        return super.addQuery(sb);
    }

    /**
     * Method hashCode ...
     *
     * @return int
     */
    @Override
    public int hashCode() {
        return getName().hashCode();
    }

    /**
     * Method equals ...
     *
     * @param obj of type Object
     * @return boolean
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        if (!super.equals(obj)) {
            return false;
        }
        Feature<?, ?, ?> feature = (Feature<?, ?, ?>) obj;
        return Objects.equals(getName(), feature.getName());
    }

    /**
     * Returns any client side options available with this component
     *
     * @return The options object that is nullable
     * @see com.jwebmp.core.base.ComponentFeatureBase#getOptions()
     */
    @Override
    public O getOptions() {
        return options;
    }

    /**
     * Use Add Query to add a query to the container
     */
    @Override
    protected abstract void assignFunctionsToComponent();

    /**
     * Returns any hierarchal assigned component
     *
     * @param component The component to use
     * @return This component
     * @see com.jwebmp.core.base.ComponentFeatureBase#setComponent(IComponentHierarchyBase)
     */
    @NotNull
    @Override
    public @org.jspecify.annotations.NonNull J setComponent(IComponentHierarchyBase<?, ?> component) {
        if (getComponent() != null) {
            getComponent().asFeatureBase().getFeatures().remove(this);
        }
        return super.setComponent(component);
    }

    /**
     * Replaces the options associated with the feature.
     *
     * @param options the replacement options to store by reference
     * @return this feature
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setOptions(O options) {
        this.options = options;
        return (J) this;
    }
}
