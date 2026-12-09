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
package com.jwebmp.core.events.unselected;

import com.guicedee.client.*;
import com.jwebmp.core.Event;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.events.services.IOnUnSelectedService;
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
public abstract class UnselectedAdapter<J extends UnselectedAdapter<J>> extends Event<GlobalFeatures, J>
        implements GlobalEvents<J> {
    /**
     * Performs a click
     *
     * @param component The component this click is going to be acting on
     */
    public UnselectedAdapter(com.jwebmp.core.base.interfaces.IComponentHierarchyBase<?, ?> component) {
        super(EventTypes.unselected, component);
    }

    @Override
    public Uni<Void> fireEvent(AjaxCall<?> call, AjaxResponse<?> response) {
        try {
            onUnselected(call, response);
            onCall();
        } catch (Exception e) {
            UnselectedAdapter.log.log(Level.SEVERE, "Error In Firing Event", e);
        }
        return Uni.createFrom().voidItem();
    }

    /**
     * Triggers on Click
     * <p>
     *
     * @param call     The physical AJAX call
     * @param response The physical Ajax Receiver
     */
    public abstract void onUnselected(AjaxCall<?> call, AjaxResponse<?> response);

    /**
     * Method onCall ...
     */
    private void onCall() {
        Set<IOnUnSelectedService> services = IGuiceContext.instance()
                .getLoader(IOnUnSelectedService.class, ServiceLoader.load(IOnUnSelectedService.class));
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
    @SuppressWarnings("unchecked")
    private void onCreate() {
        Set<IOnUnSelectedService> services = IGuiceContext.instance()
                .getLoader(IOnUnSelectedService.class, ServiceLoader.load(IOnUnSelectedService.class));
        services.forEach(service -> service.onCreate(this));
    }
}
