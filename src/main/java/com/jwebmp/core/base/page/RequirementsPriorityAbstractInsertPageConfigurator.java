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

import com.google.common.base.Strings;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.CSSLink;
import com.jwebmp.core.base.html.Script;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.references.JavascriptReference;
import com.jwebmp.core.base.servlets.enumarations.RequirementsPriority;
import com.jwebmp.core.generics.WebReference;
import com.jwebmp.core.services.IPageConfigurator;

import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_EMPTY;

abstract class RequirementsPriorityAbstractInsertPageConfigurator<
                J extends RequirementsPriorityAbstractInsertPageConfigurator<J>>
        implements IPageConfigurator<J> {
    /**
     * If this configurator is enabled
     */
    private static boolean enabled = true;

    /**
     * Method isEnabled returns the enabled of this AngularAnimatedChangePageConfigurator object.
     * <p>
     * If this configurator is enabled
     *
     * @return the enabled (type boolean) of this AngularAnimatedChangePageConfigurator object.
     */
    public static boolean isEnabled() {
        return RequirementsPriorityAbstractInsertPageConfigurator.enabled;
    }

    /**
     * Method setEnabled sets the enabled of this AngularAnimatedChangePageConfigurator object.
     * <p>
     * If this configurator is enabled
     *
     * @param mustEnable the enabled of this AngularAnimatedChangePageConfigurator object.
     */
    public static void setEnabled(boolean mustEnable) {
        RequirementsPriorityAbstractInsertPageConfigurator.enabled = mustEnable;
    }

    @Override
    public boolean enabled() {
        return RequirementsPriorityAbstractInsertPageConfigurator.enabled;
    }

    /**
     * Adds all the stuff for a given priority
     *
     * @param css        CSS
     * @param input      the hierarchy to read from
     * @param priority   the priority
     * @param javascript to return JavaScript or not
     */
    List<IComponentHierarchyBase<?, ?>> getPriorityRequirements(
            Page<?> page,
            RequirementsPriority priority,
            List<IComponentHierarchyBase<?, ?>> input,
            boolean css,
            boolean javascript) {
        Set<IComponentHierarchyBase<?, ?>> requirements = new LinkedHashSet<>();
        if (css) {
            /*List<CSSLink<?>> links = getAllCssLinks(page, priority);
            for (CSSLink<?> link : links)
            {
                if (!input.contains(link))
                {
                    requirements.add(link);
                }
            }*/
        }
        if (javascript) {
            Set<Script<?, ?>> scripts = getAllScripts(page, priority);
            for (Script<?, ?> script : scripts) {
                if (!input.contains(script)) {
                    requirements.add(script);
                }
            }
        }
        return new ArrayList<>(requirements);
    }

    /**
     * Gets all the links for all the bodies components
     *
     * @param priority the priority to return
     * @return A list of newwly contructed links
     */
    @NotNull
    List<CSSLink<?>> getAllCssLinks(Page<?> page, @NotNull RequirementsPriority priority) {
        List<CSSReference> allReferences = new ArrayList<>(page.getBody().getCssReferencesAll(priority));
        allReferences.sort(WebReference::compareTo);
        ArrayList<CSSLink<?>> allLinks = new ArrayList<>();

        for (CSSReference reference : allReferences) {
            CSSLink<?> link = new CSSLink<>(reference);
            if (reference.getSpecifiedClassName() != null
                    && !reference.getSpecifiedClassName().isEmpty()) {
                link.addClass(reference.getSpecifiedClassName());
            }
            if (!Strings.isNullOrEmpty(reference.getLinkId())) {
                link.setID(reference.getLinkId());
                link.setRenderIDAttribute(true);
            }
            reference.getAdditionalAttributes().forEach(link::addAttribute);
            if (!reference.getAdditionalOptions().isEmpty()) {
                for (String additionalOption : reference.getAdditionalOptions()) {
                    link.addAttribute(additionalOption, STRING_EMPTY);
                }
            }
            if (!allLinks.contains(link)) {
                allLinks.add(link);
            }
        }
        return allLinks;
    }

    /**
     * Gets all the scripts for all the body components
     *
     * @param priority A set of priorities
     * @return A set of newly constructed script objects
     */
    private Set<Script<?, ?>> getAllScripts(Page<?> page, RequirementsPriority priority) {
        List<JavascriptReference> allJavascripts =
                new ArrayList<>(page.getBody().getJavascriptReferencesAll(priority));
        allJavascripts.sort(WebReference::compareTo);
        Set<Script<?, ?>> allScripts = new LinkedHashSet<>();
        for (JavascriptReference reference : allJavascripts) {
            Script<?, ?> script = new Script<>(reference);
            if (!reference.getAdditionalOptions().isEmpty()) {
                for (String additionalOption : reference.getAdditionalOptions()) {
                    script.addAttribute(additionalOption, STRING_EMPTY);
                }
            }
            script.setNewLineForClosingTag(false);
            script.addAttribute("type", reference.getScriptType());
            allScripts.add(script);
        }
        return allScripts;
    }
}
