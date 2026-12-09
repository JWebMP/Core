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
import com.jwebmp.core.base.html.attributes.TableColumnAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.children.TableColumnGroupChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import lombok.extern.java.Log;

import java.util.logging.Level;

/**
 * Renders an HTML {@code col} element. Represents one or more columns inside a column group. The {@code span}
 * attribute specifies how many columns it covers.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/tables.html#the-col-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author GedMarc
 * @since 2014/12/20
 */
@Log
public class TableColumn<J extends TableColumn<J>>
        extends Component<IComponentHierarchyBase<?, ?>, TableColumnAttributes, GlobalFeatures, GlobalEvents, J>
        implements TableColumnGroupChildren {
    /**
     * Constructs a new table column
     */
    public TableColumn() {
        super(ComponentTypes.TableColumn);
    }

    /**
     * Differences Between HTML and XHTML
     * <p>
     * In HTML the base tag has no end tag.
     * <p>
     * In XHTML the base tag must be properly closed.
     */
    @Override
    protected void preConfigure() {
        super.preConfigure();
        try {
            if (getPage().getHtmlVersion().name().startsWith("X")) {
                setInlineClosingTag(true);
            }
        } catch (Exception e) {
            TableColumn.log.log(
                    Level.FINE,
                    "Unable to determine whether XHTML or HTML. Will still render correctly, just not W3 Compliant.",
                    e);
        }
    }
}
