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
