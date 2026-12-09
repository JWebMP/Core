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

import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.html.attributes.StyleAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.NoClassAttribute;
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code style} element. Contains CSS for the document. The optional {@code media} attribute
 * limits when the rules apply.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/semantics.html#the-style-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2013/11/12
 */
@SuppressWarnings("MissingClassJavaDoc")
public class Style<C extends GlobalChildren, J extends Style<C, J>>
        extends ComponentHierarchyBase<C, StyleAttributes, NoFeatures, NoEvents, J>
        implements NoIDTag, HeadChildren, NoClassAttribute {
    /**
     * Constructs a new blank Style tag
     */
    public Style() {
        super(ComponentTypes.Style);
        // get warnings in typescript now
        // addAttribute(StyleAttributes.Type, "text/css");
    }

    /**
     * Returns the raw CSS Data (getText shortcut)
     * <p>
     *
     * @return The generated css
     */
    public String getCSS() {
        return getText(0).toString();
    }

    /**
     * Sets the raw CSS Data
     * <p>
     *
     * @param cssString The css String (raw txt)
     */
    public void setCSS(String cssString) {
        setText(cssString);
    }

    /**
     * @see com.jwebmp.core.base.ComponentHierarchyBase#hashCode()
     */
    @Override
    public int hashCode() {
        return getText(0).hashCode();
    }

    /**
     * @see com.jwebmp.core.base.ComponentHierarchyBase#equals(Object)
     */
    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (Style.class.isAssignableFrom(o.getClass())) {
            return getText(0).toString().equals(((Style<?, ?>) o).getText(0).toString());
        }
        return false;
    }
}
