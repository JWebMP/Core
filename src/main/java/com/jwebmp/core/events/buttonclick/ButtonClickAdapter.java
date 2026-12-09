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
package com.jwebmp.core.events.buttonclick;

import com.guicedee.client.IGuiceContext;
import com.jwebmp.core.Event;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.events.services.IOnButtonClickService;
import com.jwebmp.core.htmlbuilder.javascript.events.enumerations.EventTypes;
import io.smallrye.mutiny.Uni;
import lombok.extern.java.Log;

import java.util.ServiceLoader;
import java.util.Set;

/**
 * This event is triggered when a button is clicked.
 *
 * @author GedMarc
 */
@Log
public abstract class ButtonClickAdapter<J extends ButtonClickAdapter<J>> extends Event<GlobalFeatures, J> {

    /**
     * This event is triggered when a button is clicked.
     *
     * @param component The component this click is going to be acting on
     */
    public ButtonClickAdapter(com.jwebmp.core.base.interfaces.IComponentHierarchyBase<?, ?> component) {
        super(EventTypes.buttonClickEvent, component);
    }

    /**
     * The method that is fired on call
     *
     * @param ajaxObject   The component that made the call
     * @param ajaxReceiver The Response Object Being Returned
     * @return
     */
    @Override
    public Uni<Void> fireEvent(AjaxCall<?> ajaxObject, AjaxResponse<?> ajaxReceiver) {
        onButtonClick(ajaxObject, ajaxReceiver);
        onCall();
        return Uni.createFrom().voidItem();
    }

    /**
     * Triggers on Activation
     * <p>
     *
     * @param ajaxObject   The physical AJAX call
     * @param ajaxReceiver The physical Ajax Receiver
     */
    public abstract void onButtonClick(AjaxCall<?> ajaxObject, AjaxResponse<?> ajaxReceiver);

    /**
     * Method onCall ...
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    private void onCall() {
        Set<IOnButtonClickService> services = IGuiceContext.instance()
                .getLoader(IOnButtonClickService.class, ServiceLoader.load(IOnButtonClickService.class));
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
        @SuppressWarnings("rawtypes")
        Set<IOnButtonClickService> services = IGuiceContext.instance()
                .getLoader(IOnButtonClickService.class, ServiceLoader.load(IOnButtonClickService.class));
        services.forEach(service -> service.onCreate(this));
    }
}
