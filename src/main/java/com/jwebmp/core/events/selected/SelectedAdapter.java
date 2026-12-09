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
package com.jwebmp.core.events.selected;

import com.guicedee.client.*;
import com.jwebmp.core.Event;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.Option;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.events.services.IOnSelectedService;
import com.jwebmp.core.htmlbuilder.javascript.events.enumerations.EventTypes;
import io.smallrye.mutiny.Uni;
import lombok.extern.java.Log;

import java.util.ServiceLoader;
import java.util.Set;
import java.util.logging.Level;

/**
 * Sets the selected attribute on the element, if the expression inside ngSelected is truthy.
 * <p>
 * A special directive is necessary because we cannot use interpolation inside the selected attribute. See the interpolation guide for more info.
 *
 * @author GedMarc
 */
@Log
public abstract class SelectedAdapter<J extends SelectedAdapter<J>> extends Event<GlobalFeatures, J>
        implements GlobalEvents<J> {
    /**
     * Performs a click
     *
     * @param component The component this click is going to be acting on
     */
    public SelectedAdapter(Option component) {
        super(EventTypes.selected, component);
    }

    @Override
    public Uni<Void> fireEvent(AjaxCall<?> call, AjaxResponse<?> response) {
        try {
            onSelected(call, response);
            onCall();
        } catch (Exception e) {
            SelectedAdapter.log.log(Level.SEVERE, "Error In Firing Event", e);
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
    public abstract void onSelected(AjaxCall<?> call, AjaxResponse<?> response);

    /**
     * Method onCall ...
     */
    private void onCall() {
        Set<IOnSelectedService> services = IGuiceContext.instance()
                .getLoader(IOnSelectedService.class, ServiceLoader.load(IOnSelectedService.class));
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
        Set<IOnSelectedService> services = IGuiceContext.instance()
                .getLoader(IOnSelectedService.class, ServiceLoader.load(IOnSelectedService.class));
        services.forEach(service -> service.onCreate(this));
    }
}
