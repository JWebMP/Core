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
import com.jwebmp.core.base.html.attributes.DeletedAttributes;
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.generics.ParagraphChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code del} element. Marks a deletion. Optional {@code cite} and {@code datetime} attributes
 * describe the change.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/edits.html#the-del-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @since 2014/12/21
 */
public class Deleted<J extends Deleted<J>>
        extends Component<ParagraphChildren, DeletedAttributes, NoFeatures, NoEvents, J>
        implements NoNewLineBeforeClosingTag, NoNewLineForRawText, NoIDTag, ParagraphChildren {
    /**
     * The text marked as deleted
     * <p>
     */
    public Deleted() {
        // No config
    }

    /**
     * The text marked as deleted
     * <p>
     *
     * @param text
     */
    public Deleted(String text) {
        super(ComponentTypes.Deleted);
        setText(text);
    }
}
