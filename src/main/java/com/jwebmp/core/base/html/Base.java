/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.core.base.html;

import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.BaseAttributes;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.html.interfaces.children.NoChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import lombok.extern.java.Log;

import java.util.logging.Level;

/**
 * Renders an HTML {@code base} element. Sets the document's base URL or default navigation target. Use {@code
 * href} and {@code target}.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/semantics.html#the-base-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2013/11/12
 */
@Log
public class Base<J extends Base<J>> extends Component<NoChildren, BaseAttributes, NoFeatures, NoEvents, J>
        implements NoIDTag, NoClosingTag, HeadChildren, NoClosingBracket, NoClassAttribute {

    /**
     * Serial Version for all Components and their compatibility
     */

    /**
     * Constructs a base instance with the given reference
     *
     * @param baseReference
     */
    public Base(String baseReference) {
        this();
        addAttribute(BaseAttributes.HRef, baseReference);
    }

    /**
     * Constructs a new Base
     */
    public Base() {
        super(ComponentTypes.Base);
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
            if (getPage().getBrowser().getHtmlVersion().name().startsWith("X")) {
                setInlineClosingTag(true);
            }
        } catch (Exception e) {
            Base.log.log(
                    Level.FINE,
                    "Unable to determine whether XHTML or HTML. Will still render correctly, just not W3 Compliant.",
                    e);
        }
    }
}
