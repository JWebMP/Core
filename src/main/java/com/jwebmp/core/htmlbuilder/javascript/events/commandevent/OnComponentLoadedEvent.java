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

package com.jwebmp.core.htmlbuilder.javascript.events.commandevent;

import com.jwebmp.core.Event;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.events.enumerations.EventTypes;
import io.smallrye.mutiny.Uni;

/**
 * This class enables a JQuery call to execute a java function directly after it
 * is rendered
 * <p>
 *
 * @author MMagon
 * @since 2012-12-30
 */
public abstract class OnComponentLoadedEvent<J extends OnComponentLoadedEvent<J>> extends Event<GlobalFeatures, J> {
    public OnComponentLoadedEvent(IComponentHierarchyBase<?, ?> component) {
        super(EventTypes.performCommand, component);
    }

    @Override
    public void assignFunctionsToComponent() {
        String jQuery = "jw.env.controller.makeCall(jw.env.controller.makeEmptyArticle('"
                + getComponent().asBase().getID()
                + "','" + getClassCanonicalName() + "'," + renderVariables() + "));" + getNewLine();

        addQuery(new StringBuilder(jQuery));
    }

    @Override
    public Uni<Void> fireEvent(AjaxCall<?> call, AjaxResponse<?> response) {
        perform(call, response);
        return Uni.createFrom().voidItem();
    }

    /**
     * Executes the JavaScript lines of code directly after the component is executed
     *
     * @param call     The call object
     * @param response The response object
     */
    public abstract void perform(AjaxCall<?> call, AjaxResponse<?> response);
}
