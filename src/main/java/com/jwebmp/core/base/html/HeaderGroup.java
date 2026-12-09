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
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.HeaderGroupChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code hgroup} element. Groups a heading with related content such as a subtitle or tagline.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/sections.html#the-hgroup-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @since 2014/12/21
 */
public class HeaderGroup<J extends HeaderGroup<J>>
        extends Component<HeaderGroupChildren, NoAttributes, GlobalFeatures, GlobalEvents, J> implements BodyChildren {

    /**
     * Definition and Usage<p>
     * <p>
     * The hgroup tag is used to group heading elements.<p>
     * <p>
     * The &lt;hgroup&gt; element is used to group a set of h1 to h6 elements, when a heading has multiple levels (subheadings). Browser Support<p>
     * <p>
     * The numbers in the table specify the first browser version that fully supports the element. Element<p>
     * &lt;hgroup&gt; 5.0 9.0 4.0 4.1 11.1
     * <p>
     * <p>
     * Differences Between HTML 4.01 and HTML5<p>
     * <p>
     * The &lt;hgroup&gt; tag is new in HTML5.<p>
     * <p>
     *
     * @author GedMarc
     * @since 2014/12/21
     */
    public HeaderGroup() {
        super(ComponentTypes.HeaderGroup);
    }
}
