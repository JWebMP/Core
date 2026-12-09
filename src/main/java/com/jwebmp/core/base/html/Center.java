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
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders the obsolete HTML {@code center} element for legacy markup. Use CSS alignment when authoring new
 * content.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/obsolete.html#non-conforming-features">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class Center<J extends Center<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, NoFeatures, NoEvents, J>
        implements NoIDTag, NoClassAttribute, NoNewLineBeforeClosingTag, NoNewLineForRawText {

    private static final Center centerInstance = new Center();

    /**
     * Constructs a new centerInstance placement. Better to use the static option
     */
    private Center() {
        super(ComponentTypes.Center);
    }

    /**
     * Returns the shared legacy centering component.
     *
     * @return the mutable shared instance
     */
    public static Center getCenterInstance() {
        return Center.centerInstance;
    }

    /**
     * Creates a legacy centering component.
     *
     * @return a new independent center element
     */
    public static Center getNewInstance() {
        return new Center();
    }
}
