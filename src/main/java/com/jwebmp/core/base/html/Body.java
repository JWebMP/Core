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
package com.jwebmp.core.base.html;

import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.BodyAttributes;
import com.jwebmp.core.base.html.interfaces.ContainerType;
import com.jwebmp.core.base.html.interfaces.LayoutHandler;
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.BodyFeatures;
import com.jwebmp.core.base.html.interfaces.children.HtmlChildren;
import com.jwebmp.core.base.html.interfaces.children.PageChildren;
import com.jwebmp.core.base.html.interfaces.events.BodyEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.services.IBody;
import com.jwebmp.core.services.IPage;
import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML {@code body} element. Contains the document content. JWebMP also uses the body to collect
 * resources and event scripts.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/sections.html#the-body-element">HTML Living Standard</a>
 * @param <F> the supported feature type
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @version 1.0
 * @since 2013/11/20
 */
public class Body<F extends BodyFeatures, J extends Body<F, J>>
        extends Component<BodyChildren, BodyAttributes, F, BodyEvents, J>
        implements PageChildren, HtmlChildren, LayoutHandler, ContainerType, IBody<F, J> {

    /**
     * If this body has rendered the scripts on itself
     */
    private boolean renderedScripts;

    /**
     * Instantiates an empty body
     */
    public Body() {
        this(null);
    }

    /**
     * Constructs a new Body with the given Page input
     *
     * @param page
     */
    public Body(IPage<?> page) {
        super(ComponentTypes.Body);
        if (page != null) {
            setPage(page);
        }
        setID("body");
    }

    /**
     * Sets the width and height of the body and its owning page to 100% and sets both margins to zero.
     *
     * @return this body
     */
    @SuppressWarnings("unchecked")
    @Override
    public @NotNull J setFullScreen() {
        addStyle("width:100%;height:100%;margin:0px;");
        getPage().addStyle("width:100%;height:100%;margin:0px;");
        return (J) this;
    }

    /**
     * Returns the recorded script-rendering state.
     *
     * @return {@code true} if the scripts are marked rendered, initially {@code false}
     */
    @Override
    public boolean isRenderedScripts() {
        return renderedScripts;
    }

    /**
     * Records whether the body scripts have been rendered.
     *
     * @param renderedScripts the new script-rendering state
     * @return this body
     */
    @Override
    public @org.jspecify.annotations.NonNull J setRenderedScripts(boolean renderedScripts) {
        this.renderedScripts = renderedScripts;
        return (J) this;
    }
}
