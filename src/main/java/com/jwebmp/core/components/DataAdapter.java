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
package com.jwebmp.core.components;

import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;

import jakarta.validation.constraints.NotNull;

/**
 * This Class is a data adapter
 *
 * @param <C> The specified global children
 * @param <A> The given component data adapaters
 * @param <F> The given features
 * @param <E> The given events
 * @param <J> This component
 * @author GedMarc
 * @since 01 Jan 2016
 */
public class DataAdapter<
                C extends IComponentHierarchyBase<?, ?>,
                A extends Enum<?> & AttributeDefinitions,
                F extends GlobalFeatures,
                E extends GlobalEvents,
                J extends DataAdapter<C, A, F, E, J>>
        extends Div<C, A, F, E, J> {

    private IComponentHierarchyBase<?, ?> linkedComponent;
    private String dataAdapterID;

    /**
     * The component this data adapter should render on
     *
     * @param linkedComponent
     */
    public DataAdapter(IComponentHierarchyBase<?, ?> linkedComponent) {
        setLinkedComponent(linkedComponent);
    }

    /**
     * Returns the identifier of the adapter variable.
     *
     * @return the current data adapter identifier
     */
    @JsonRawValue
    @JsonValue
    public String getDAID() {
        return dataAdapterID;
    }

    /**
     * Returns only this data adapters ID for the JSON rendering
     *
     * @return
     */
    @NotNull
    @Override
    public String toString() {
        return getDAID();
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + getLinkedComponent().hashCode();
        result = 31 * result + (getDataAdapterID() != null ? getDataAdapterID().hashCode() : 0);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataAdapter)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }

        DataAdapter<?, ?, ?, ?, ?> that = (DataAdapter<?, ?, ?, ?, ?>) o;

        if (!getLinkedComponent().equals(that.getLinkedComponent())) {
            return false;
        }
        return getDataAdapterID() != null
                ? getDataAdapterID().equals(that.getDataAdapterID())
                : that.getDataAdapterID() == null;
    }

    /**
     * Returns the component currently linked to this data adapter.
     *
     * @return the linked component, or {@code null} when disconnected
     */
    public IComponentHierarchyBase<?, ?> getLinkedComponent() {
        return linkedComponent;
    }

    /**
     * Returns the identifier of the adapter variable.
     *
     * @return the current data adapter identifier
     */
    public String getDataAdapterID() {
        return dataAdapterID;
    }

    /**
     * Stores the data adapter identifier. Linking a new component can replace it with an identifier derived from
     *     that component.
     *
     * @param dataAdapterID the identifier to store
     */
    public final void setDataAdapterID(String dataAdapterID) {
        this.dataAdapterID = dataAdapterID;
    }

    /**
     * Moves the adapter variable registration to the supplied component. The variable is first removed from the
     *     previous component and the new identifier is derived from the supplied component's ID.
     *
     * @param linkedComponent the new component, or {@code null} to detach
     */
    public final void setLinkedComponent(IComponentHierarchyBase<?, ?> linkedComponent) {
        if (this.linkedComponent != null) {
            this.linkedComponent.asFeatureBase().removeVariable(getDAID());
        }
        this.linkedComponent = linkedComponent;
        if (linkedComponent != null) {
            setDataAdapterID("da" + linkedComponent.asBase().getID());
            linkedComponent.asFeatureBase().addVariable(getDAID());
        }
    }
}
