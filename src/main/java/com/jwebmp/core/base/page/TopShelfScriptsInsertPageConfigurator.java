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

package com.jwebmp.core.base.page;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.html.Comment;
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.RequirementsPriority;

import com.jwebmp.core.services.*;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TopShelfScriptsInsertPageConfigurator
        extends RequirementsPriorityAbstractInsertPageConfigurator<TopShelfScriptsInsertPageConfigurator> {
    public TopShelfScriptsInsertPageConfigurator() {
        // No config required
    }

    @Override
    public Integer sortOrder() {
        return Integer.MAX_VALUE - 9;
    }

    @NotNull
    @Override
    public IPage<?> configure(IPage<?> pageIn) {
        Page page = (Page) pageIn;
        if (!page.isConfigured() && enabled()) {
            List<IComponentHierarchyBase<?, ?>> reqs =
                    getPriorityRequirements(page, RequirementsPriority.Top_Shelf, new ArrayList<>(), true, true);
            if (!reqs.isEmpty()) {
                page.getHead().add(new Comment<>("Priority [" + RequirementsPriority.Top_Shelf + "] Values"));
            }
            reqs.forEach(a -> page.getHead().add((HeadChildren) a));
        }
        return page;
    }
}
