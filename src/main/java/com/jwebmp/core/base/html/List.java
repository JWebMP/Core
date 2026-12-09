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
