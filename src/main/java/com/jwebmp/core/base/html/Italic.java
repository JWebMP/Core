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
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.interfaces.IIcon;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code i} element. Marks text in a distinct voice or category, such as a technical term or an
 * idiom.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-i-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class Italic<J extends Italic<J>>
        extends Component<GlobalChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements NoNewLineBeforeClosingTag,
                NoNewLineForRawText,
                NoIDTag,
                ParagraphChildren,
                ListItemChildren,
                FormChildren,
                IIcon<IComponentHierarchyBase<?, ?>, J> {
    /**
     * Constructs a new paragraph child of Italic
     */
    public Italic() {
        this(null);
    }

    /**
     * *
     * Constructs a new italic section with the given text
     * <p>
     *
     * @param text
     */
    public Italic(String text) {
        super(ComponentTypes.Italic);
        setText(text);
    }

    /**
     * Returns the CSS class used by this icon component.
     *
     * @return an empty string because this icon uses the italic element
     */
    @Override
    public String getClassName() {
        return "";
    }

    /**
     * Returns the component rendered as the icon.
     *
     * @return this italic element
     */
    @Override
    public IComponentHierarchyBase<?, ?> getIconComponent() {
        return this;
    }
}
