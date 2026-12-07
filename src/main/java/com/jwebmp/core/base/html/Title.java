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
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code title} element. Supplies the document title used by the browser and other user agents.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/semantics.html#the-title-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2013/11/12
 */
public class Title<J extends Title<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, NoFeatures, NoEvents, J>
        implements NoIDTag,
                HeadChildren,
                OneValidTag,
                NoClassAttribute,
                NoNewLineForRawText,
                NoNewLineBeforeChildren,
                NoNewLineBeforeClosingTag {

    /**
     * Constructs a blank title
     */
    public Title() {
        this(null);
    }

    /**
     * Constructs a header title
     *
     * @param title
     * 		The title of the page
     */
    public Title(String title) {
        super("title", ComponentTypes.HeadTitle);
        setText(title);
    }

    /**
     * Returns the document title stored as text in this element.
     *
     * @return the current title text
     */
    public String getTitle() {
        return getText(0).toString();
    }

    /**
     * Sets the pages title.
     *
     * @param title
     * 		The title of the page
     */
    public void setTitle(String title) {
        setText(title);
    }
}
