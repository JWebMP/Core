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
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code br} element. Inserts a line break within text, such as between lines of an address or
 * poem.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-br-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class LineBreak<J extends LineBreak<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, NoFeatures, NoEvents, J>
        implements NoNewLineBeforeClosingTag, NoClosingTag, NoNewLineForRawText, NoIDTag {

    private static final LineBreak br = new LineBreak();

    /**
     * Inserts a new object of a line break. Rather access this class statically.
     */
    private LineBreak() {
        super(ComponentTypes.LineBreak);
    }

    /**
     * Returns the shared line-break component.
     *
     * @return the shared {@code br} element
     */
    public static LineBreak getLineBreak() {
        return LineBreak.br;
    }

    /**
     * Inserts a new object of a line break. Rather access this class statically if not applying custom styling.
     * <p>
     *
     * @return A new instance of a line break
     */
    public static LineBreak getNewInstance() {
        return new LineBreak();
    }
}
