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
import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import com.jwebmp.core.base.html.attributes.KeyGenAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders the obsolete HTML {@code keygen} element for legacy markup. Represents the retired key generation form
 * control.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/obsolete.html#non-conforming-features">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @version 1.0
 * @since 2015/02/09
 */
public class KeyGen<J extends KeyGen<J>>
        extends Component<IComponentHierarchyBase<?, ?>, KeyGenAttributes, GlobalFeatures, GlobalEvents, J> {
    /**
     * Constructs a new KeyGen
     */
    public KeyGen() {
        this(null);
    }

    /**
     * Constructs a new KeyGen with the given name
     * <p>
     *
     * @param name
     * 		The name
     */
    public KeyGen(String name) {
        super(ComponentTypes.KeyGen);
        addAttribute(GlobalAttributes.Name, name);
    }
}
