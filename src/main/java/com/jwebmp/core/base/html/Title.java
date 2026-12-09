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
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code title} element. Supplies the document title used by the browser and other user agents.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/semantics.html#the-title-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2013/11/12
 */
public class Title<J extends Title<J>>
        extends Component<IComponentHierarchyBase<?, ?>, NoAttributes, NoFeatures, NoEvents, J>
        implements NoIDTag,
                HeadChildren,
                OneValidTag,
                NoClassAttribute,
                NoNewLineForRawText,
                NoNewLineBeforeChildren,
                NoNewLineBeforeClosingTag {

    /**
     * Constructs a blank title
     */
    public Title() {
        this(null);
    }

    /**
     * Constructs a header title
     *
     * @param title
     * 		The title of the page
     */
    public Title(String title) {
        super("title", ComponentTypes.HeadTitle);
        setText(title);
    }

    /**
     * Returns the document title stored as text in this element.
     *
     * @return the current title text
     */
    public String getTitle() {
        return getText(0).toString();
    }

    /**
     * Sets the pages title.
     *
     * @param title
     * 		The title of the page
     */
    public void setTitle(String title) {
        setText(title);
    }
}
