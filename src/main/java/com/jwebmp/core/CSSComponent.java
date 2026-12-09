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

import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.base.servlets.interfaces.ICSSComponent;
import jakarta.validation.constraints.NotNull;

/**
 * Extention of a component with no HTML. Renders the ID and all references to it as a class name instead of ID form
 * <p>
 *
 * @param <J>
 * @author GedMarc
 * @since 2015/04/24
 */
public class CSSComponent<J extends CSSComponent<J>>
        extends Component<GlobalChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements GlobalChildren, ICSSComponent {
    /**
     * Constructs a new CSS Class with the given features and events associated
     * <p>
     *
     * @param className
     */
    public CSSComponent(String className) {
        super(ComponentTypes.CSSClass);
        setID(className);
    }

    /**
     * CSS Components don't render any HTML
     *
     * @param tabCount
     * @return
     */
    @Override
    @NotNull
    protected StringBuilder renderHTML(int tabCount) {
        return new StringBuilder();
    }

    /**
     * Returns the component rendering for JQuery string Requires the rendering for component is set
     * <p>
     *
     * @return $(' # x ').
     */
    @NotNull
    @Override
    public String getJQueryID() {
        return "$(\'" + getID(true) + "\').";
    }

    /**
     * Returns the ID with the . in the front of it
     * <p>
     *
     * @param jQueryHolder Anything
     *                     <p>
     * @return An ID starting with .
     */
    @NotNull
    @Override
    public String getID(boolean jQueryHolder) {
        return StaticStrings.STRING_DOT + getID();
    }

    /**
     * Returns the CSS identifier derived from the inherited component identifier.
     *
     * @return the identifier with each hash character replaced by a period
     */
    @NotNull
    @Override
    public String getID() {
        return super.getID().replace(StaticStrings.CHAR_HASH, StaticStrings.CHAR_DOT);
    }
}
