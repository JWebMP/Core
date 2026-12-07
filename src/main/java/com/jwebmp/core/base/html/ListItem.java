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
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.ListChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code li} element. Represents an item in a list. In an ordered list, {@code value} can assign
 * its ordinal.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-li-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @version 1.0
 * @since forever
 */
public class ListItem<J extends ListItem<J>>
        extends Component<ListItemChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements ListChildren, NoNewLineForRawText, ListItemChildren {
    /**
     * Constructs a blank text List Item
     */
    public ListItem() {
        this("");
    }

    /**
     * Constructs a list item with the given text
     *
     * @param text
     */
    public ListItem(String text) {
        super(ComponentTypes.ListItem);
        setText(text);
    }

    /**
     * Returns a list item of the specified text
     *
     * @param textToAdd
     *
     * @return
     */
    public ListItemChildren addItem(String textToAdd) {
        ListItem<?> li = new ListItem<>(textToAdd);
        add(li);
        return li;
    }

    /**
     * Returns a list of the specified text
     *
     * @param textToAdd
     *
     * @return
     */
    public List<?, ?, ?, ?> addList(String textToAdd) {
        ListItem<?> lit = new ListItem<>(textToAdd);
        List<?, ?, ?, ?> li = new List<>(false);
        lit.add(li);
        super.add(li);
        return li;
    }
}
