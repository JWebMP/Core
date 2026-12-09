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
import com.jwebmp.core.base.html.attributes.AppletAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders the obsolete HTML {@code applet} element for legacy markup. Represents legacy applet markup.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/obsolete.html#non-conforming-features">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @since @version @author MMagon
 */
public class Applet<J extends Applet<J>>
        extends Component<IComponentHierarchyBase<?, ?>, AppletAttributes, GlobalFeatures, GlobalEvents, J> {

    /**
     * Serial Version for all Components and their compatibility
     */

    /**
     * Constructs a new applet
     */
    public Applet() {
        super(ComponentTypes.Applet.getComponentTag(), ComponentTypes.Applet);
        setTiny(true);
    }
}
