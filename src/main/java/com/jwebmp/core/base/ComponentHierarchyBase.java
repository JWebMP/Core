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
package com.jwebmp.core.base;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Strings;
import com.guicedee.client.IGuiceContext;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import com.jwebmp.core.Event;
import com.jwebmp.core.Feature;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.interfaces.AttributeDefinitions;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentFeatureBase;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.interfaces.ICssClassName;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.references.JavascriptReference;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.base.servlets.interfaces.ICSSComponent;
import com.jwebmp.core.databind.*;
import com.jwebmp.core.htmlbuilder.css.themes.Theme;
import com.jwebmp.core.htmlbuilder.javascript.events.interfaces.IEvent;
import com.jwebmp.core.services.IPage;
import jakarta.validation.constraints.NotNull;
import lombok.extern.java.Log;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.stream.Collectors;

import static java.util.Comparator.comparing;

/**
 * Provides the Hierarchy for any component. Manages children and parent relationships
 *
 * @param <C> All allowed children
 * @param <A> All attributes for this component
 * @param <F> All features allowed for this component
 * @param <E> All events allowed for this component
 * @param <J> Always this class
 * @author GedMarc
 * @since 24 Apr 2016
 */
@Log
@SuppressWarnings({"unchecked", "MissingClassJavaDoc"})
public class ComponentHierarchyBase<
                C extends GlobalChildren,
                A extends Enum<?> & AttributeDefinitions,
                F extends GlobalFeatures,
                E extends GlobalEvents,
                J extends ComponentHierarchyBase<C, A, F, E, J>>
        extends ComponentThemeBase<A, F, E, J> implements IComponentHierarchyBase<C, J> {

    /**
     * The list of children of this component
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<C> children;

    /**
     * My Parent
     */
    @JsonIgnore
    private IComponentHierarchyBase<?, ?> parent;

    /**
     * The list of class names for this object
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Set<String> classes;

    /**
     * My Page
     */
    @JsonIgnore
    private IPage<?> page;

    /**
     * if children should be rendered
     */
    private boolean renderChildren = true;

    /**
     * Constructs a new component that can be part of a tree
     *
     * @param componentType The component type of the class
     */
    public ComponentHierarchyBase(@NotNull ComponentTypes componentType) {
        super(componentType);
    }

    /**
     * Returns a Hierarchy Base interface of this component
     *
     * @return The smaller neater version as a child hierarchy
     */
    @NotNull
    @SuppressWarnings("unused")
    public IComponentHierarchyBase<C, J> asHierarchyBase() {
        return this;
    }

    /**
     * Finds the event in all this components and child components
     *
     * @param eventId
     * @return
     * @see ComponentEventBase#findEvent(String)
     */
    @Override
    public ComponentEventBase<?, ?, ?> findEvent(@NotNull String eventId) {
        for (C child : getChildren()) {
            for (Object jScript : child.cast().asHierarchyBase().getEventsAll()) {
                if (jScript == null) {
                    continue;
                }
                if (((Event<?, ?>) jScript).getID().equals(eventId)) {
                    return (ComponentEventBase<?, ?, ?>) jScript;
                }
            }
        }
        return null;
    }

    /**
     * @param tiny whether to use compact HTML for this component and its descendants
     * @return this component
     */
    @Override
    @NotNull
    public @org.jspecify.annotations.NonNull J setTiny(boolean tiny) {
        getChildren().stream()
                .filter(Objects::nonNull)
                .parallel()
                .forEach(child -> child.cast().asBase().setTiny(tiny));
        return super.setTiny(tiny);
    }

    /**
     * Returns the parent id for the parent property so JSON doesn't go circular
     *
     * @return
     */
    @JsonProperty("parent")
    private String getParentJSON() {
        if (getParent() != null) {
            return getParent().asBase().getID();
        }
        return null;
    }

    /**
     * @return CSS resource references required by the component hierarchy
     */
    @Override
    @NotNull
    public Set<CSSReference> getCssReferencesAll() {
        Set<CSSReference> allCss = super.getCssReferencesAll();
        getChildren().forEach(child -> {
            if (child != null) {
                for (Object jScript : child.cast().asDependencyBase().getCssReferencesAll()) {
                    allCss.add((CSSReference) jScript);
                }
            }
        });
        return allCss;
    }

    /**
     * @return JavaScript resource references required by the component hierarchy
     */
    @Override
    @NotNull
    public Set<JavascriptReference> getJavascriptReferencesAll() {
        Set<JavascriptReference> allJs = super.getJavascriptReferencesAll();
        getChildren().forEach(child -> {
            if (child != null) {
                for (Object jScript : child.cast().asDependencyBase().getJavascriptReferencesAll()) {
                    if (jScript != null) {
                        allJs.add((JavascriptReference) jScript);
                    }
                }
            }
        });
        return allJs;
    }

    /**
     * Method hashCode ...
     *
     * @return int
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Method equals ...
     *
     * @param o of type Object
     * @return boolean
     */
    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    /**
     * Method destroy ...
     */
    @Override
    public void destroy() {
        if (children != null) {
            for (C next : children) {
                try {
                    next.destroy();
                } catch (Exception e) {
                    ComponentHierarchyBase.log.log(Level.SEVERE, "UUnable to destroy", e);
                }
            }
        }
        if (children != null) {
            children.clear();
            children = null;
        }
        if (classes != null) {
            classes.clear();
            classes = null;
        }
        super.destroy();
    }

    /**
     * Collects the non-null features registered in the child hierarchy.
     *
     * @return a new insertion-ordered set of distinct features
     */
    @NotNull
    @SuppressWarnings("unused")
    public Set<Feature<?, ?, ?>> getFeaturesAll() {
        Set<Feature<?, ?, ?>> allFeatures = new LinkedHashSet<>();
        getChildrenHierarchy().forEach(child -> {
            if (child != null) {
                for (Object event : child.asFeatureBase().getFeatures()) {
                    if (event != null) {
                        allFeatures.add((Feature<?, ?, ?>) event);
                    }
                }
            }
        });
        return allFeatures;
    }

    /**
     * Takes an instance and wraps around the component
     * <p>
     * e.g. BSRow.wrap(div) = iv class="row"myComponent//div
     *
     * @param component
     * @return
     */
    @NotNull
    @SuppressWarnings("unchecked")
    @Override
    public <T extends IComponentHierarchyBase<?, ?>> T wrap(@NotNull T component) {
        IComponentHierarchyBase existingParent = component.getParent();
        if (existingParent != null) {
            existingParent.remove(component);
            existingParent.add(this);
        }
        getChildren().add((C) component);
        return component;
    }

    /**
     * Takes all children and embeds them into the current children hierarchy
     * None of the details for the transient container is kept
     * <p>
     * e.g. myComponent.embed(div)
     *
     * @param component
     * @return
     */
    @NotNull
    @SuppressWarnings("unchecked")
    @Override
    public <T extends IComponentHierarchyBase<?, ?>> T embed(@NotNull T component) {
        component.getChildren().stream().filter(Objects::nonNull).forEach(a -> add((C) a));
        return component;
    }

    /**
     * Add a new child to this component
     * <p>
     *
     * @param newChild The child to be added
     *                 <p>
     * @return The new child added
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J add(@NotNull C newChild) {
        if (newChild == null) {
            return (J) this;
        }
        if (!getChildren().contains(newChild)) {
            newChild.cast().asHierarchyBase().setParent(this);
            newChild.cast().asHierarchyBase().setTiny(isTiny());
            newChild.cast().asHierarchyBase().setPage(getPage());
            IComponentHierarchyBase c = (IComponentHierarchyBase) newChild;
            c.setTiny(isTiny());
            boolean added = getChildren().add(newChild);
        }
        /* if (added)
        {
            Set<IOnComponentAdded> components = IGuiceContext.loaderToSet(ServiceLoader.load(IOnComponentAdded.class));
            for (IOnComponentAdded component : components)
            {
                component.onComponentAdded(this, (ComponentHierarchyBase<?, ?, ?, ?, ?>) newChild);
            }
        }*/

        return (J) this;
    }

    @Override
    protected void init() {
        super.init();
    }

    /**
     * Add a new child to this component
     * <p>
     *
     * @param newChild The child to be added
     *                 <p>
     * @return The new child added
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J add(@NotNull Integer position, @NotNull C newChild) {
        if (newChild == null) {
            return (J) this;
        }
        newChild.cast().asHierarchyBase().setParent(this);
        newChild.cast().asHierarchyBase().setTiny(isTiny());
        newChild.cast().asHierarchyBase().setPage(getPage());
        getChildren().add(position, newChild);
        return (J) this;
    }

    /**
     * Returns null sets the text
     *
     * @param text Sets this tags raw text, does not add a component
     * @return J Always this class
     * @see com.jwebmp.core.base.interfaces.IComponentHierarchyBase#add(String)
     */
    @Override
    @SuppressWarnings("unchecked")
    @NotNull
    public J add(@NotNull String text) {
        setText(text);
        return (J) this;
    }

    /**
     * Adds the given CSS Class Name with the given references
     * <p>
     *
     * @param classComponent Adds a class as a component to this object
     * @return This class
     */
    @Override
    @SuppressWarnings("unchecked")
    public J addClass(@NotNull ICSSComponent<?> classComponent) {
        String className = classComponent.getID();
        add((C) classComponent);
        if (!getClasses().contains(className)) {
            addClass(className);
        }
        return (J) this;
    }

    /**
     * Adds the given CSS Class Name with the given references
     * <p>
     *
     * @param className Adds a class as a component to this object
     * @return This class
     * @see com.jwebmp.core.base.interfaces.IComponentHierarchyBase#addClass(ICSSComponent)
     */
    @Override
    public J addClass(ICssClassName className, ICssClassName... classNames) {
        addClass(className);
        for (ICssClassName name : classNames) {
            addClass(name);
        }
        return (J) this;
    }

    /**
     * Collects named data objects into this component's mutable object map.
     *
     * @return this component's object map populated with entries from the hierarchy
     */
    @Override
    public Map<String, Object> getAngularObjectsAll() {
        Map<String, Object> map = getJsonObjects();
        for (IComponentHierarchyBase<?, ?> next : getChildrenHierarchy(true)) {
            processAngularObjects(next, map);
        }
        return map;
    }

    /**
     * @return the live child list, initialized to an empty mutable list when unset
     */
    @Override
    @NotNull
    public final List<C> getChildren() {
        if (children == null) {
            children = new CopyOnWriteArrayList<>();
        }
        return children;
    }

    /**
     * Replaces the child list directly. Use {@link #add(GlobalChildren)} to attach an individual child.
     *
     * @param children the list to store by reference, or {@code null} to reset the list
     */
    public void setChildren(List<C> children) {
        this.children = children;
    }

    /**
     * @return the unique set containing this component and its descendants
     */
    @Override
    @NotNull
    public Set<IComponentHierarchyBase<?, ?>> getChildrenHierarchy() {
        return getChildrenHierarchy(true);
    }

    /**
     * @param includeSelf whether to include this component
     * @return the unique set of matching components in the hierarchy
     */
    @Override
    @NotNull
    public Set<IComponentHierarchyBase<?, ?>> getChildrenHierarchy(boolean includeSelf) {
        Set<IComponentHierarchyBase<?, ?>> components = new LinkedHashSet<>();
        if (includeSelf) {
            components.add(this);
        }
        getChildrenHierarchy(components);

        return components;
    }

    /**
     * Adds the descendants of this component to the supplied set.
     *
     * @param componentsToAddTo the mutable set to extend
     * @return the supplied set
     */
    @Override
    @NotNull
    public Set<IComponentHierarchyBase<?, ?>> getChildrenHierarchy(
            @NotNull Set<IComponentHierarchyBase<?, ?>> componentsToAddTo) {
        getChildren().forEach(child -> {
            if (child != null) {
                componentsToAddTo.add((IComponentHierarchyBase<?, ?>) child);
                child.cast().asHierarchyBase().getChildrenHierarchy(componentsToAddTo);
            }
        });
        return componentsToAddTo;
    }

    /**
     * @return the set of events registered throughout the component hierarchy
     */
    @Override
    @NotNull
    public Set<IEvent<?, ?>> getEventsAll() {
        Set<IEvent<?, ?>> allEvents = new LinkedHashSet<>();
        getChildrenHierarchy(true).stream().filter(Objects::nonNull).forEach(child -> {
            for (Object event : child.asEventBase().getEvents()) {
                if (event != null) {
                    allEvents.add((IEvent<?, ?>) event);
                }
            }
        });
        return allEvents;
    }

    /**
     * Returns the associated page, creating a page and associating it with the hierarchy when unset.
     *
     * @return the page associated with this component
     */
    @Override
    @NotNull
    public IPage<?> getPage() {
        if (page == null) {
            setPage(new Page<>());
        }
        return page;
    }

    /**
     * @return the parent component, or {@code null} if the component has no parent
     */
    @Override
    public IComponentHierarchyBase<?, ?> getParent() {
        return parent;
    }

    /**
     * Sets the parent reference. Child-list attachment is handled by the hierarchy's add and remove operations.
     *
     * @param parent the parent reference, or {@code null} to clear it
     * @return this component
     */
    @Override
    @NotNull
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setParent(IComponentHierarchyBase<?, ?> parent) {
        this.parent = parent;
        return (J) this;
    }

    /**
     * Adds a class name to the class list
     * <p>
     *
     * @param className The class name to add
     *                  <p>
     * @return True if it was added, false if it already existed
     */
    @Override
    @NotNull
    @SuppressWarnings("unchecked")
    public J addClass(@NotNull String className) {
        getClasses().add(className);
        return (J) this;
    }

    /**
     * Removes a class name from this component
     * <p>
     *
     * @param className Class Name to Remove
     *                  <p>
     * @return True if the class was removed, False if the class was not part of the collection
     */
    @Override
    @SuppressWarnings("unchecked")
    public J removeClass(String className) {
        getClasses().remove(className);
        return (J) this;
    }

    /**
     * Removes a class name from this component
     * <p>
     *
     * @param className Class Name to Remove
     *                  <p>
     * @return True if the class was removed, False if the class was not part of the collection
     */
    @Override
    @SuppressWarnings("unchecked")
    public J removeClass(String className, String... classNames) {
        this.removeClass(className);
        for (String name : classNames) {
            this.removeClass(name);
        }
        return (J) this;
    }

    /**
     * Enumeration to remove
     *
     * @param className
     * @return
     */
    @Override
    public J removeClass(@NotNull Enum<?> className, Enum<?>... classNames) {
        this.removeClass(className);
        for (Enum<?> name : classNames) {
            this.removeClass(name);
        }
        return (J) this;
    }

    /**
     * Enumeration to remove
     *
     * @param className
     * @return
     */
    @Override
    public boolean removeClass(@NotNull Enum<?> className) {
        if (getClasses().contains(className.toString())) {
            getClasses().remove(className.toString());
            return true;
        } else {
            return false;
        }
    }

    /**
     * Method addClass ...
     *
     * @param className of type ICssClassName
     * @return J
     * @see com.jwebmp.core.base.interfaces.IComponentHierarchyBase#addClass(ICssClassName)
     */
    @Override
    @NotNull
    @SuppressWarnings("unchecked")
    public J addClass(@NotNull ICssClassName className) {
        getClasses().add(className.toString());
        return (J) this;
    }

    /**
     * @return the live set of CSS class names, initialized to an empty insertion-ordered set when unset
     */
    @Override
    @NotNull
    public Set<String> getClasses() {
        if (classes == null) {
            classes = new LinkedHashSet<>();
        }
        return classes;
    }

    /**
     * @param classes the set to store by reference, or {@code null} to reset it
     * @return this component
     */
    @NotNull
    @SuppressWarnings("unchecked")
    @Override
    public @org.jspecify.annotations.NonNull J setClasses(Set<String> classes) {
        this.classes = classes;
        return (J) this;
    }

    /**
     * Set the theme applied to this component
     * <p>
     *
     * @param theme The JQuery UI theme to apply to the component
     * @see com.jwebmp.core.base.interfaces.IComponentHierarchyBase#addTheme(Theme)
     */
    @Override
    @NotNull
    @SuppressWarnings("unchecked")
    public J addTheme(@NotNull Theme theme) {
        if (!getThemes().contains(theme)) {
            getThemes().add(theme);
            addClass(theme.getClassName());
        }

        return (J) this;
    }

    /**
     * @return the JavaScript variable declarations collected from the component hierarchy
     */
    @Override
    @NotNull
    public Set<String> getVariablesAll() {
        Set<String> allVariables = new TreeSet<>();
        getChildrenHierarchy().forEach(child -> {
            if (child != null) {
                for (Object o : child.asFeatureBase().getVariables()) {
                    if (o != null) {
                        allVariables.add(o.toString());
                    }
                }
            }
        });
        return allVariables;
    }

    /**
     * @param events requested loading events, unused by the base implementation
     * @return {@code null} in the base implementation
     */
    @Override
    public IComponentHierarchyBase<C, ?> getLoadingPart(IEvent... events) {
        // todo update to use injected component for loader holder
        /*  if (JWebMPSiteBinder.loadingPartClass != null)
        {
            ComponentHierarchyBase<?, ?, ?, GlobalEvents, ?> loadingPart = (ComponentHierarchyBase<?, ?, ?, GlobalEvents, ?>) IGuiceContext.get(JWebMPSiteBinder.loadingPartClass);
            loadingPart.setID(getID());
            for (IEvent<GlobalFeatures, ?> event : events)
            {
                loadingPart.addEvent(event);
            }
            return (IComponentHierarchyBase<C, ?>) loadingPart;
        }*/
        return null;
    }

    @Override
    protected StringBuilder renderHTML(int tabCount) {
        boolean renderChildren = true;
        Set<IOnComponentHtmlRender> htmlRenderTriggers =
                IGuiceContext.loaderToSet(ServiceLoader.load(IOnComponentHtmlRender.class));
        for (IOnComponentHtmlRender htmlRenderTrigger : htmlRenderTriggers) {
            try {
                boolean result = htmlRenderTrigger.onHtmlRender((ComponentHierarchyBase<?, ?, ?, ?, ?>) this);
                if (!result) {
                    renderChildren = result;
                }
            } catch (Throwable T) {
                log.log(Level.WARNING, "Error in processing html render interceptor", T);
            }
        }
        if (!isInitialized() || !isConfigured()) {
            checkAssignedFunctions();
        }
        setRenderChildren(renderChildren);
        var render = super.renderHTML(tabCount);
        return render;
    }

    /**
     * Returns if this object has children or not
     * <p>
     *
     * @return true if there are children attached
     */
    @Override
    public boolean hasChildren() {
        return !getChildren().isEmpty();
    }

    /**
     * Takes a component off this components child list
     * <p>
     *
     * @param childToRemove The child object to remove from this list
     *                      <p>
     * @return True if the child was part of this components children's list
     */
    @Override
    public boolean remove(C childToRemove) {
        getChildren().remove(childToRemove);
        return true;
    }

    /**
     * *
     * Returns all the JavaScript for all the components
     *
     * @return
     */
    @Override
    @NotNull
    public StringBuilder renderJavascriptAll() {
        preConfigure();
        StringBuilder sb = new StringBuilder();
        Set<String> allScripts = new LinkedHashSet<>();
        Set<StringBuilder> queries = getQueriesAll();
        queries.forEach(a -> {
            if (!Strings.isNullOrEmpty(a.toString())) {
                allScripts.add(a.toString());
            }
        });
        allScripts.forEach(sb.append(getNewLine())::append);
        return sb;
    }

    /**
     * Configures the page and all its components
     *
     * @see ComponentHTMLAttributeBase#preConfigure()
     */
    @Override
    protected void preConfigure() {
        if (!isConfigured()) {
            setNewLineForClosingTag(hasChildren());
        }
        super.preConfigure();
        if (isStartOfRender()) {
            Set<IOnComponentConfigured> components =
                    IGuiceContext.loaderToSet(ServiceLoader.load(IOnComponentConfigured.class));
            for (IOnComponentConfigured component : components) {
                try {
                    component.onComponentConfigured(null, this);
                } catch (Throwable T) {
                    log.log(Level.SEVERE, "Error on component added", T);
                }
            }
        } else {
            getProperties().put("ComponentConfigured", true);
        }
    }

    /**
     * Renders the classes array as an in-line class string
     *
     * @return
     * @see ComponentHTMLAttributeBase#renderClasses()
     */
    @Override
    @NotNull
    protected StringBuilder renderClasses() {
        StringBuilder sb = new StringBuilder();
        Set<String> eachClass = getClasses();
        eachClass.forEach(a -> sb.append(a).append(StaticStrings.STRING_SPACE));
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb;
    }

    @Override
    public void checkAssignedFunctions() {
        super.checkAssignedFunctions();
    }

    /**
     * @see ComponentHTMLAttributeBase#cloneComponent()
     */
    @Override
    @NotNull
    @SuppressWarnings("unchecked")
    public J cloneComponent() {
        ComponentHierarchyBase<?, ?, ?, ?, ?> cloned = super.cloneComponent();
        //noinspection CastCanBeRemovedNarrowingVariableType
        return (J) cloned;
    }

    /**
     * @return the script fragments collected from the component hierarchy and its features and events
     */
    @Override
    @NotNull
    public Set<StringBuilder> getQueriesAll() {
        Set<StringBuilder> reallyAllQueries = new LinkedHashSet<>();
        Set<IComponentHierarchyBase<?, ?>> allComponents = getChildrenHierarchy(true);
        Consumer<? super IComponentHierarchyBase<?, ?>> action =
                componentQuery -> processComponentQueries(componentQuery, reallyAllQueries);
        for (IComponentHierarchyBase<?, ?> allComponent : allComponents) {
            if (allComponent != null) {
                action.accept(allComponent);
            }
        }
        return reallyAllQueries;
    }

    /**
     * Processes the queries
     *
     * @param componentQuery
     * @param reallyAllQueries
     */
    @SuppressWarnings("unchecked")
    private void processComponentQueries(
            @NotNull IComponentHierarchyBase<?, ?> componentQuery, @NotNull Set<StringBuilder> reallyAllQueries) {
        reallyAllQueries.addAll(getQueries());
        @SuppressWarnings("rawtypes")
        List<ComponentFeatureBase<?, ?>> features =
                new ArrayList(componentQuery.asFeatureBase().getFeatures());
        features.forEach(feature -> reallyAllQueries.add(feature.renderJavascript()));
        features.sort(comparing(ComponentFeatureBase::getSortOrder));
        Set<GlobalEvents> events =
                (Set<GlobalEvents>) componentQuery.asEventBase().getEvents();

        events.forEach(event -> reallyAllQueries.add(
                ((IComponentFeatureBase<?, ?>) event).asFeatureBase().renderJavascript()));

        features.sort(comparing(ComponentFeatureBase::getSortOrder));
    }

    /**
     * @param page the page to associate with the hierarchy, or {@code null} to reset the association
     * @return this component
     */
    @Override
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setPage(IPage<?> page) {
        this.page = page;
        getChildren().stream()
                .filter(Objects::nonNull)
                .forEach(child -> child.cast().asHierarchyBase().setPage(page));
        return (J) this;
    }

    /**
     * Processes the angular objects into a map
     *
     * @param next
     * @param map
     */
    private void processAngularObjects(@NotNull IComponentHierarchyBase<?, ?> next, @NotNull Map<String, Object> map) {
        for (Map.Entry<String, Object> entry :
                next.asAngularBase().getJsonObjects().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null) {
                try {
                    map.put(key, value);
                } catch (ClassCastException cce) {
                    ComponentHierarchyBase.log.log(
                            Level.WARNING, "Incorrect Object Type, Perhaps JavaScriptPart?", cce);
                } catch (Exception e) {
                    ComponentHierarchyBase.log.log(Level.WARNING, "Unable to render angular object", e);
                }
            }
        }
    }

    /**
     * Iterates through all the children checking if a boolean property has been placed, Returns the first instance of true or always false
     *
     * @param propertyName
     * @param returnBool
     * @return
     */
    @SuppressWarnings("unused")
    public boolean readChildrenPropertyFirstResult(String propertyName, boolean returnBool) {
        for (IComponentHierarchyBase<?, ?> next : getChildrenHierarchy(true)) {
            if (next != null) {
                if (next.asBase().getProperties().containsKey(propertyName)) {
                    String propertyValue =
                            next.asBase().getProperties().get(propertyName).toString();
                    try {
                        return Boolean.parseBoolean(propertyValue);
                    } catch (Exception e) {
                        ComponentHierarchyBase.log.log(Level.WARNING, "Property value was not a boolean.", e);
                    }
                }
            }
        }
        return false;
    }

    /**
     * Returns the first parent in the chain of the class type
     *
     * @param <T>        The class type
     * @param parentType The type to look for
     * @return
     */
    @Override
    public <T extends IComponentHierarchyBase<?, ?>> T findParent(Class<T> parentType) {
        return findParent(this, parentType);
    }

    /**
     * Recursive method for going through the parent base
     *
     * @param root       The root
     * @param parentType The parent type
     * @return
     */
    @SuppressWarnings("unchecked")
    private <T extends IComponentHierarchyBase<?, ?>> T findParent(
            @NotNull IComponentHierarchyBase<?, ?> root, @NotNull Class<T> parentType) {
        if (root.getParent() != null) {
            T found;
            found = (T) root.getParent();
            while (found != null && !parentType.isAssignableFrom(found.getClass())) {
                found = (T) found.getParent();
            }
            return found;
        }
        return null;
    }

    /**
     * Method findChild ...
     *
     * @param childType of type Class T
     * @return T
     */
    @SuppressWarnings({"unchecked", "unused"})
    @Override
    public <T extends IComponentHierarchyBase<?, ?>> T findChild(@NotNull Class<T> childType) {
        return (T) getChildren().stream()
                .filter(componentHierarchyBase ->
                        componentHierarchyBase.getClass().equals(childType))
                .findFirst()
                .orElse(null);
    }

    /**
     * Convenience method for checking if a tag has already been added as a child
     * <p>
     *
     * @param classType The Tag type to check for
     *                  <p>
     * @return The Obvious
     */
    @SuppressWarnings("unused")
    protected boolean containsClass(@NotNull Class<?> classType) {
        for (C next : getChildren()) {
            if (next.getClass().equals(classType)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Renders each child
     *
     * @return
     * @see ComponentHTMLBase#renderChildren()
     */
    @Override
    @NotNull
    protected StringBuilder renderChildren() {

        StringBuilder sb = new StringBuilder();
        if (!renderChildren) {
            return sb;
        }
        if (renderBeforeChildren() != null) {
            sb.append(renderBeforeChildren());
        }
        // CopyOnWriteArraySet<C> objects = new CopyOnWriteArraySet<>();
        // objects.addAll(getChildren());
        getChildren().stream()
                // objects.stream()
                .filter(Objects::nonNull)
                .forEach(child -> {
                    if (child instanceof ComponentHierarchyBase<?, ?, ?, ?, ?> chb) {
                        try {
                            sb.append(getNewLine())
                                    .append(chb.renderHTML(getCurrentTabIndents() + (chb.isTiny() ? 0 : 1)));
                        } catch (Exception e) {
                            log.log(
                                    Level.SEVERE,
                                    "Cannot work on child object - "
                                            + child.getClass().getCanonicalName() + "\n, adding to the tree\n",
                                    e);
                        }
                    }
                });
        if (renderAfterChildren() != null) {
            sb.append(renderAfterChildren());
        }
        return sb;
    }

    /**
     * Reports whether the closing tag starts on a new line.
     *
     * @return {@code true} for a component with children outside tiny rendering mode, or the configured value
     *     otherwise
     */
    @Override
    @NotNull
    public Boolean isNewLineForClosingTag() {
        if (hasChildren() && !isTiny()) {
            return true;
        } else {
            return super.isNewLineForClosingTag();
        }
    }

    /**
     * Renders String content before the children tags are rendered
     * <p>
     *
     * @return Custom HTML String to be inserted before Children tags
     * @see ComponentHTMLBase#renderBeforeChildren()
     */
    @Override
    protected StringBuilder renderBeforeChildren() {
        return null;
    }

    /**
     * Renders String content after the children tags are rendered
     * <p>
     *
     * @return Custom HTML String to be inserted after Children tags
     * @see ComponentHTMLBase#renderAfterChildren()
     */
    @Override
    protected StringBuilder renderAfterChildren() {
        return null;
    }

    private Set<IConfiguration> configurations;

    /**
     * @return the live configuration set, initialized to an empty mutable set when unset
     */
    @Override
    public Set<IConfiguration> getConfigurations() {
        if (configurations == null) {
            configurations = new CopyOnWriteArraySet<>();
        }
        return configurations;
    }

    public J addConfiguration(IConfiguration configuration) {
        getConfigurations().add(configuration);
        return (J) this;
    }

    /**
     * @param <T> the requested configuration type
     * @param configurationType the class or interface used to filter configurations
     * @param childrenHierarchy whether to include descendants as well as this component
     * @return configurations assignable to the requested type
     */
    public <T> Set<T> getConfigurations(Class<T> configurationType, boolean childrenHierarchy) {
        Set<T> out = new LinkedHashSet<>();
        if (childrenHierarchy) {
            for (IComponentHierarchyBase<?, ?> iComponentHierarchyBase : getChildrenHierarchy(true)) {
                ComponentHierarchyBase chb = (ComponentHierarchyBase) iComponentHierarchyBase;
                out.addAll((Set<T>) chb.getConfigurations().stream()
                        .filter(b -> configurationType.isAssignableFrom(b.getClass()))
                        .collect(Collectors.toSet()));
            }
        } else {
            out.addAll((Collection<? extends T>) getConfigurations().stream()
                    .filter(b -> configurationType.isAssignableFrom(b.getClass()))
                    .collect(Collectors.toList()));
        }
        return out;
    }

    /**
     * @return whether this component renders its children, true by default
     */
    public boolean isRenderChildren() {
        return renderChildren;
    }

    /**
     * @param renderChildren whether subsequent rendering includes this component's children
     * @return this component
     */
    public @org.jspecify.annotations.NonNull J setRenderChildren(boolean renderChildren) {
        this.renderChildren = renderChildren;
        return (J) this;
    }
}
