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
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.NoClassAttribute;
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import lombok.extern.java.Log;

import java.util.logging.Level;

/**
 * Renders an HTML {@code hr} element. Represents a thematic break within paragraph-level content.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-hr-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
@Log
public class HorizontalRule<J extends HorizontalRule<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, NoFeatures, NoEvents, J>
        implements NoIDTag, NoClassAttribute {
    private static final HorizontalRule hr = new HorizontalRule();

    public HorizontalRule() {
        super("hr", ComponentTypes.HorizontalRule);
        setInlineClosingTag(true);
    }

    /**
     * Returns the shared thematic-break component.
     *
     * @return the mutable shared horizontal rule
     */
    public static HorizontalRule<?> getInstance() {
        return HorizontalRule.hr;
    }

    /**
     * Creates a thematic-break component.
     *
     * @return a new independent horizontal rule
     */
    public static HorizontalRule<?> getNewInstance() {
        return new HorizontalRule<>();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return false;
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
            HorizontalRule.log.log(
                    Level.FINE,
                    "Unable to determine whether XHTML or HTML. Will still render correctly, just not W3 Compliant.",
                    e);
        }
    }
}
