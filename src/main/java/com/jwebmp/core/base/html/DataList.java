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
