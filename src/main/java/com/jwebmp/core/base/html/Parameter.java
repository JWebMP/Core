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
import com.jwebmp.core.base.html.attributes.ParameterAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.ObjectTagChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import lombok.extern.java.Log;

import java.util.logging.Level;

/**
 * Renders the obsolete HTML {@code param} element for legacy markup. Represents obsolete named parameter markup
 * for an embedded object.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/obsolete.html#non-conforming-features">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @version 1.0
 * @since Mar 1, 2015
 */
@Log
public class Parameter<J extends Parameter<J>>
        extends Component<IComponentHierarchyBase<?, ?>, ParameterAttributes, GlobalFeatures, GlobalEvents, J>
        implements ObjectTagChildren, NoNewLineBeforeClosingTag, NoNewLineForRawText {

    /**
     *
     */
    public Parameter() {
        super(ComponentTypes.Parameter);
    }

    /**
     * Differences Between HTML and XHTML
     * <p>
     * In HTML the base tag has no end tag.
     * <p>
     * In XHTML the base tag must be properly closed.
     */
    @Override
    protected void preConfigure() {
        super.preConfigure();
        try {
            if (getPage().getHtmlVersion().name().startsWith("X")) {
                setInlineClosingTag(true);
            }
        } catch (Exception e) {
            Parameter.log.log(
                    Level.FINE,
                    "Unable to determine whether XHTML or HTML. Will still render correctly, just not W3 Compliant.",
                    e);
        }
    }
}
