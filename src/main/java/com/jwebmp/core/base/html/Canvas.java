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
import com.jwebmp.core.base.html.attributes.CanvasAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code canvas} element. Provides a bitmap drawing surface. Use {@code width} and {@code
 * height} to set the bitmap dimensions.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/canvas.html#the-canvas-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @version 1.0
 * @since forever, was created for the jwimagemap
 */
public class Canvas<J extends Canvas<J>>
        extends Component<IComponentHierarchyBase<?, ?>, CanvasAttributes, GlobalFeatures, GlobalEvents, J>
        implements NoNewLineBeforeClosingTag {

    /**
     * Constructs a new canvas
     */
    public Canvas() {
        super(ComponentTypes.Canvas);
    }
}
