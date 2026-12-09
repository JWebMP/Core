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
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.children.FieldSetChildren;
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code fieldset} that groups form controls. A {@link Legend} child may supply the group's
 * caption. The HTML {@code disabled} attribute disables controls in the group, except those in its first
 * legend.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-fieldset-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class FieldSet<J extends FieldSet<J>> extends Component<FieldSetChildren, NoAttributes, NoFeatures, NoEvents, J>
        implements FormChildren {
    /**
     * The legend if any is applied
     */
    private Legend<?> legend;

    /**
     * Constructs a new instance of Field Set
     */
    public FieldSet() {
        super(ComponentTypes.FieldSet);
    }

    /**
     * Reads the text from the legend managed by this fieldset.
     *
     * @return the legend's text
     * @throws NullPointerException if no legend has been configured
     */
    public String getLegendText() {
        return legend.getText(0).toString();
    }

    /**
     * Sets the legend text, creating and attaching a {@code legend} child when needed.
     *
     * @param legendText the text to store in the legend
     * @see <a href="https://html.spec.whatwg.org/multipage/form-elements.html#the-legend-element">HTML legend
     *     element</a>
     */
    public void setLegendText(String legendText) {
        if (legend == null) {
            legend = new Legend<>();
            legend.setText(legendText);
            asHierarchyBase().add(legend);
        } else {
            legend.setText(legendText);
        }
    }

    /**
     * Returns the legend managed by this fieldset.
     *
     * @return the current legend, or {@code null} before legend text is set
     */
    public Legend<?> getLegend() {
        return legend;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }
}
