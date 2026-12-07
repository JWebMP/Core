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
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.children.DataListChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code datalist} of suggested values. An input's {@code list} attribute can refer to its
 * ID.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-datalist-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class DataList<J extends DataList<J>>
        extends Component<DataListChildren, NoAttributes, NoFeatures, NoEvents, J> {
    /**
     * Creates a new DataList with the given.
     * <p>
     */
    public DataList() {
        this(null);
    }

    /**
     * Creates a new DataList with the given.
     * <p>
     *
     * @param id The ID of the data list to be linked with the Input Tag
     */
    public DataList(String id) {
        super(ComponentTypes.DataList);
        setID(id);
    }
}
