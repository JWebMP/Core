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
package com.jwebmp.core.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentThemeBase;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.references.JavascriptReference;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.htmlbuilder.css.themes.Theme;

import jakarta.validation.constraints.NotNull;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * A Theme-Able Component. Only requirement is a tag, keeping it separate for the many different ways that other developers have done their
 * themes
 *
 * @param <A>
 * 		Set of attributes
 * @param <F>
 * 		Any features attached
 * @param <E>
 * 		Any events
 * @param <J>
 * 		This class
 *
 * @author GedMarc
 * @since 23 Apr 2016
 */
public class ComponentThemeBase<
                A extends Enum<?> & AttributeDefinitions,
                F extends GlobalFeatures,
                E extends GlobalEvents,
                J extends ComponentThemeBase<A, F, E, J>>
        extends ComponentDataBindingBase<A, F, E, J> implements IComponentThemeBase<J> {
    /**
     * The associated theme
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Set<Theme> themes;

    /**
     * Constructs a theme controller for a component
     *
     * @param componentType
     */
    public ComponentThemeBase(ComponentTypes componentType) {
        super(componentType);
    }

    /**
     * Returns a Theme Base interface of this component
     *
     * @return
     */
    @SuppressWarnings("unused")
    public IComponentThemeBase<J> asThemeBase() {
        return this;
    }

    /**
     * Adds stylesheets declared by active themes to the component's stylesheet references.
     *
     * @return the live dependency set including the added theme stylesheets
     */
    @Override
    @NotNull
    public Set<CSSReference> getCssReferencesAll() {
        Set<CSSReference> allCss = super.getCssReferencesAll();
        getThemes().forEach((Theme feature) -> {
            for (CSSReference next : feature.getCssReferences()) {
                if (allCss.contains(next)) {
                    continue;
                }
                allCss.add(next);
            }
        });
        return allCss;
    }

    /**
     * Adds scripts declared by active themes to the component's script references.
     *
     * @return the live dependency set including the added theme scripts
     */
    @Override
    @NotNull
    public Set<JavascriptReference> getJavascriptReferencesAll() {
        Set<JavascriptReference> allJs = super.getJavascriptReferencesAll();
        getThemes().forEach((Theme feature) -> allJs.addAll(feature.getJavascriptReferences()));
        return allJs;
    }

    /**
     * Returns the parents theme or the applied theme
     * <p>
     *
     * @return The theme
     */
    @Override
    @NotNull
    public Set<Theme> getThemes() {
        if (themes == null) {
            themes = new LinkedHashSet<>();
        }
        return themes;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public void destroy() {
        if (themes != null) {
            themes.clear();
            themes = null;
        }
        super.destroy();
    }
}
