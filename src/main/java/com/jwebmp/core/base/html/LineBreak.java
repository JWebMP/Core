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
 * Renders an HTML {@code br} element. Inserts a line break within text, such as between lines of an address or
 * poem.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-br-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 */
public class LineBreak<J extends LineBreak<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, NoFeatures, NoEvents, J>
        implements NoNewLineBeforeClosingTag, NoClosingTag, NoNewLineForRawText, NoIDTag {

    private static final LineBreak br = new LineBreak();

    /**
     * Inserts a new object of a line break. Rather access this class statically.
     */
    private LineBreak() {
        super(ComponentTypes.LineBreak);
    }

    /**
     * Returns the shared line-break component.
     *
     * @return the shared {@code br} element
     */
    public static LineBreak getLineBreak() {
        return LineBreak.br;
    }

    /**
     * Inserts a new object of a line break. Rather access this class statically if not applying custom styling.
     * <p>
     *
     * @return A new instance of a line break
     */
    public static LineBreak getNewInstance() {
        return new LineBreak();
    }
}
