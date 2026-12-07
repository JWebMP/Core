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
import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.jwebmp.core.base.html.interfaces.DisplayObjectType;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.ListChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an ordered {@code ol} or unordered {@code ul} list. The constructor selects the tag and items render
 * as {@code li}.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-ol-element">HTML Living Standard</a>
 * @see <a href="https://html.spec.whatwg.org/multipage/grouping-content.html#the-ul-element">HTML unordered list</a>
 * @param <A> the supported attribute type
 * @param <E> the supported event type
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class List<
                C extends ListChildren,
                A extends Enum<?> & AttributeDefinitions,
                E extends GlobalEvents,
                J extends List<C, A, E, J>>
        extends Component<C, A, GlobalFeatures, E, J> implements ListChildren, DisplayObjectType, ListItemChildren {
    /**
     * Constructs an unordered list
     */
    public List() {
        this(false);
    }

    /**
     * Specifies if the list is ordered or unordered
     *
     * @param orderedList
     */
    public List(boolean orderedList) {
        super(
                orderedList ? "ol" : "ul",
                orderedList ? ComponentTypes.OrderedList : ComponentTypes.UnorderedList,
                false);
    }

    /**
     * Adds a list item to this list
     *
     * @param textToAdd
     * @return
     */
    public ListItem<?> addItem(String textToAdd) {
        ListItem<?> li = new ListItem<>(textToAdd);
        add((C) li);
        return li;
    }

    /**
     * Returns a list of the specified text
     *
     * @param textToAdd
     * @return
     */
    @SuppressWarnings("unchecked")
    public List<?, ?, ?, ?> addList(String textToAdd) {
        ListItem<?> lit = new ListItem<>(textToAdd);
        List<?, ?, ?, ?> li = new List<>(false);
        lit.add(li);
        add((C) lit);
        return li;
    }
}
