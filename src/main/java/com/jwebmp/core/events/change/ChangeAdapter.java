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
package com.jwebmp.core.events.change;

import com.jwebmp.core.Event;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.events.services.IOnChangeService;
import com.jwebmp.core.htmlbuilder.javascript.events.enumerations.EventTypes;
import io.smallrye.mutiny.Uni;
import lombok.extern.java.Log;

import java.util.ServiceLoader;
import java.util.Set;
import java.util.logging.Level;

/**
 * Handles all events. Over-ride methods.
 *
 * @author GedMarc
 */
@Log
public abstract class ChangeAdapter<J extends ChangeAdapter<J>> extends Event<GlobalFeatures, J>
        implements GlobalEvents<J> {
    /**
     * Performs on a change
     *
     * @param component The component that will react will a change occurs
     */
    public ChangeAdapter(IComponentHierarchyBase<?, ?> component) {
        super(EventTypes.change, component);
    }

    @Override
    public Uni<Void> fireEvent(AjaxCall<?> call, AjaxResponse<?> response) {
        try {
            onChange(call, response);
            onCall();
        } catch (Exception e) {
            ChangeAdapter.log.log(Level.SEVERE, "Error In Firing Event", e);
        }
        return Uni.createFrom().voidItem();
    }

    /**
     * Triggers on Change
     * <p>
     *
     * @param call     The physical AJAX call
     * @param response The physical Ajax Receiver
     */
    public abstract void onChange(AjaxCall<?> call, AjaxResponse<?> response);

    /**
     * Method onCall ...
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void onCall() {
        Set<IOnChangeService> services = com.guicedee.client.IGuiceContext.instance()
                .getLoader(IOnChangeService.class, ServiceLoader.load(IOnChangeService.class));
        services.forEach(service -> service.onCall(this));
    }

    @Override
    protected void preConfigure() {
        if (!isConfigured()) {
            onCreate();
        }
        super.preConfigure();
    }

    /**
     * Occurs when the event is called
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void onCreate() {
        Set<IOnChangeService> services = com.guicedee.client.IGuiceContext.instance()
                .getLoader(IOnChangeService.class, ServiceLoader.load(IOnChangeService.class));
        services.forEach(service -> service.onCreate(this));
    }
}
