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
import com.jwebmp.core.base.html.attributes.LinkAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.*;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import jakarta.validation.constraints.NotNull;
import lombok.extern.java.Log;

/**
 * Renders an HTML {@code a} element. {@link #setDirectToAddress(String)} sets its hyperlink destination
 * and {@link #setTargetFrameName(String)} sets the browsing context for navigation.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-a-element">HTML Living Standard</a>
 * @author GedMarc
 */
@Log
public class Link<J extends Link<J>> extends Component<GlobalChildren, LinkAttributes, GlobalFeatures, GlobalEvents, J>
        implements BodyChildren, NoNewLineForRawText, ListItemChildren, ListChildren, FormChildren, HeadChildren {
    /**
     * The address directing to
     */
    private String directToAddress;
    /**
     * The target frame
     */
    private String targetFrameName;

    /**
     * Constructs a new A tag
     */
    public Link() {
        super("a", ComponentTypes.Link);
    }

    /**
     * Creates a link directly to the address in the current window
     * <p>
     *
     * @param directToAddress The address to redirect to
     */
    public Link(String directToAddress) {
        this(directToAddress, null);
    }

    /**
     * Creates a link directly to the address in the specified target frame
     * <p>
     *
     * @param directToAddress The address to redirect to
     * @param targetFrameName The frame to redirect
     */
    public Link(String directToAddress, String targetFrameName) {
        this(directToAddress, targetFrameName, (String) null);
    }

    /**
     * Creates a link directly to the address in the specified target frame
     * <p>
     *
     * @param directToAddress The address to redirect to
     * @param targetFrameName The frame to redirect
     * @param text            Includes raw text in the link
     */
    public Link(String directToAddress, String targetFrameName, String text) {
        super("a", ComponentTypes.Link);
        this.directToAddress = directToAddress;
        this.targetFrameName = targetFrameName;
        if (directToAddress != null) {
            addAttribute(LinkAttributes.HRef, directToAddress);
        }
        if (targetFrameName != null) {
            addAttribute(LinkAttributes.Target, targetFrameName);
        }
        setText(text);
    }

    /**
     * Creates a link directly to the address in the specified target frame
     * <p>
     *
     * @param directToAddress The address to redirect to
     * @param targetFrameName The frame to redirect
     * @param component       Includes raw text in the link
     */
    public Link(String directToAddress, String targetFrameName, IComponentHierarchyBase<?, ?> component) {
        super("a", ComponentTypes.Link);
        this.directToAddress = directToAddress;
        this.targetFrameName = targetFrameName;
        if (directToAddress != null) {
            addAttribute(LinkAttributes.HRef, directToAddress);
        }
        if (targetFrameName != null) {
            addAttribute(LinkAttributes.Target, targetFrameName);
        }
        add(component);
    }

    /**
     * @return the destination assigned through the hyperlink API, or {@code null} if unset
     */
    public String getDirectToAddress() {
        return directToAddress;
    }

    /**
     * Updates the link destination and the HTML {@code href} attribute.
     *
     * @param directToAddress the relative or absolute destination URL
     * @return this link
     * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#attr-a-href">HTML href attribute</a>
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setDirectToAddress(String directToAddress) {
        this.directToAddress = directToAddress;
        addAttribute(LinkAttributes.HRef, directToAddress);
        return (J) this;
    }

    /**
     * @return the browsing context target assigned through the hyperlink API, or {@code null} if unset
     */
    public String getTargetFrameName() {
        return targetFrameName;
    }

    /**
     * Updates the browsing context target and the HTML {@code target} attribute.
     *
     * @param targetFrameName a browsing context name or a keyword such as {@code _blank}
     * @return this link
     * @see <a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#attr-a-target">HTML target attribute</a>
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setTargetFrameName(String targetFrameName) {
        this.targetFrameName = targetFrameName;
        addAttribute(LinkAttributes.Target, targetFrameName);
        return (J) this;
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
