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
