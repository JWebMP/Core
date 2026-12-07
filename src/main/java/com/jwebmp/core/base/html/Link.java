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
