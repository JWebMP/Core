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

import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.children.*;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.utilities.TextUtilities;
import jakarta.validation.constraints.NotNull;

/**
 * Renders an HTML comment. Supply comment text that conforms to the HTML comment syntax.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/syntax.html#comments">HTML Living Standard</a>
 * @author GedMarc
 */
public class Comment<J extends Comment<J>>
        extends ComponentHierarchyBase<NoChildren, NoAttributes, NoFeatures, NoEvents, J>
        implements HtmlChildren, HeadChildren, ImageMapChildren, BodyChildren, PageChildren {
    /**
     * Adds the specified comment in a comment block for HTML
     * <p>
     *
     * @param comment
     */
    public Comment(String comment) {
        super(ComponentTypes.Comment);
        setText(comment);
    }

    /**
     * Over-rides the render HTML tag
     * <p>
     *
     * @param tabCount The specified tab count
     *                 <p>
     * @return A customized string for comments
     */
    @Override
    @NotNull
    protected StringBuilder renderHTML(int tabCount) {
        if (getText(0).length() == 0) {
            return new StringBuilder();
        }
        return !isTiny()
                ? new StringBuilder(TextUtilities.getTabString(tabCount) + "<!-- " + getText(0) + " -->")
                : new StringBuilder();
    }
}
