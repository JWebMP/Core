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
package com.jwebmp.core.events.mouseup;

import com.guicedee.client.*;
import com.jwebmp.core.Event;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.events.services.IOnMouseUpService;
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
public abstract class MouseUpAdapter<J extends MouseUpAdapter<J>> extends Event<GlobalFeatures, J>
        implements GlobalEvents<J> {
    /**
     * Performs a click
     *
     * @param component The component this click is going to be acting on
     */
    public MouseUpAdapter(com.jwebmp.core.base.interfaces.IComponentHierarchyBase<?, ?> component) {
        super(EventTypes.mouseUp, component);
    }

    @Override
    public Uni<Void> fireEvent(AjaxCall<?> call, AjaxResponse<?> response) {
        try {
            onMouseUp(call, response);
            onCall();
        } catch (Exception e) {
            MouseUpAdapter.log.log(Level.SEVERE, "Error In Firing Event", e);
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
    public abstract void onMouseUp(AjaxCall<?> call, AjaxResponse<?> response);

    /**
     * Method onCall ...
     */
    private void onCall() {
        Set<IOnMouseUpService> services = IGuiceContext.instance()
                .getLoader(IOnMouseUpService.class, ServiceLoader.load(IOnMouseUpService.class));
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
        Set<IOnMouseUpService> services = IGuiceContext.instance()
                .getLoader(IOnMouseUpService.class, ServiceLoader.load(IOnMouseUpService.class));
        services.forEach(service -> service.onCreate(this));
    }
}
