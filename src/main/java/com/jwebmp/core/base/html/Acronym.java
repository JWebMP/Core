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
import com.jwebmp.core.base.client.HTMLVersions;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.HtmlChildren;
import com.jwebmp.core.base.html.interfaces.children.NoChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import lombok.extern.java.Log;

import java.io.Serializable;
import java.util.logging.Level;

/**
 * Renders the obsolete HTML {@code acronym} element for legacy markup. Use an abbreviation element for newly
 * authored content.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/obsolete.html#non-conforming-features">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2014 09 22
 */
@Log
public class Acronym<J extends Acronym<J>> extends Component<NoChildren, NoAttributes, NoFeatures, GlobalEvents, J>
        implements NoNewLineBeforeClosingTag, NoNewLineForRawText, HtmlChildren, BodyChildren, Serializable, NoIDTag {

    /**
     * Constructs an Acronym
     * <p>
     *
     * @param text
     */
    public Acronym(String text) {
        this();
        setText(text);
    }

    /**
     * Constructs an Acronym
     * <p>
     */
    public Acronym() {
        super(ComponentTypes.Acronym.getComponentTag(), ComponentTypes.Acronym);
    }

    /**
     * Differences Between HTML and HTML 5
     * <p>
     * The &gt;acronym&lt; tag is not supported in HTML5. Use the &gt;abbr&lt; tag instead.
     */
    @Override
    protected void preConfigure() {
        super.preConfigure();
        try {
            if (getPage().getBrowser().getHtmlVersion() == HTMLVersions.HTML5) {
                setTag("abbr");
            }
        } catch (Exception e) {
            Acronym.log.log(Level.FINE, "Unable to determine whether HTML or HTML5. Document type not set?", e);
        }
    }
}
