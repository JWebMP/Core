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
import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.ImageMapChildren;
import com.jwebmp.core.base.html.interfaces.children.MapChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code map} element. Groups image-map areas. Its {@code name} identifies the map for an
 * image's {@code usemap} attribute.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/image-maps.html#the-map-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2013/11/22
 */
public class Map<J extends Map<J>> extends Component<MapChildren, NoAttributes, GlobalFeatures, GlobalEvents, J>
        implements ImageMapChildren {

    /**
     * Constructs a new Map for use with the Image Map Useless really without
     */
    public Map() {
        super(ComponentTypes.Map);
    }

    /**
     * Adds the absolute CSS Configuration, and sets the name to the ID of the Map
     */
    @Override
    protected void preConfigure() {
        super.preConfigure();
        addAttribute(GlobalAttributes.Name, getID());
    }
}
