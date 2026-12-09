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

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.CSSLinkAttributes;
import com.jwebmp.core.base.html.interfaces.NoClosingTag;
import com.jwebmp.core.base.html.interfaces.NoFeatures;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.html.interfaces.children.NoChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import lombok.extern.java.Log;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Renders an HTML {@code link} element. References an external resource, typically a stylesheet. Use {@code
 * href}, {@code rel} and optional {@code media}.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/semantics.html#the-link-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2013/11/12
 */
@Log
public class CSSLink<J extends CSSLink<J>> extends Component<NoChildren, CSSLinkAttributes, NoFeatures, NoEvents, J>
        implements NoClosingTag, HeadChildren {

    /**
     * If this link is a theme link
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Boolean themeLink;
    /**
     * An applied linked reference
     */
    private CSSReference linkedReference;

    /**
     * Constructs an empty link
     */
    public CSSLink() {
        super(ComponentTypes.CSSLink);
        setRenderIDAttribute(false);
    }

    /**
     * Constructs a new Head Link
     *
     * @param linkedReference
     */
    public CSSLink(CSSReference linkedReference) {
        this(linkedReference.toString());
        this.linkedReference = linkedReference;
    }

    /**
     * The CSS file link
     *
     * @param cssFile The file to route
     */
    public CSSLink(String cssFile) {
        super("link", ComponentTypes.CSSLink);
        addAttribute(CSSLinkAttributes.Type, "text/css");
        addAttribute(CSSLinkAttributes.Rel, "stylesheet");
        addAttribute(CSSLinkAttributes.HRef, cssFile);
        setInlineClosingTag(false);
    }

    /**
     * Creates a new header link with the given properties
     *
     * @param type
     * @param rel
     * @param href
     */
    public CSSLink(String type, String rel, String href) {
        super("link", ComponentTypes.CSSLink);
        if (type != null) {
            addAttribute(CSSLinkAttributes.Type, type);
        }
        if (rel != null) {
            addAttribute(CSSLinkAttributes.Rel, rel);
        }
        if (href != null) {
            addAttribute(CSSLinkAttributes.HRef, href);
        }
        setInlineClosingTag(false);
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
            if (getPage().getBrowser().getHtmlVersion().name().startsWith("X")) {
                setInlineClosingTag(true);
            }
        } catch (Exception e) {
            log.log(
                    Level.WARNING,
                    "Unable to determine whether XHTML or HTML. Will still render correctly, just not W3 Compliant.",
                    e);
        }
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Is a valid equals clause
     * <p>
     *
     * @param obj <p>
     * @return
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CSSLink)) {
            return false;
        }
        CSSLink lin = (CSSLink) obj;

        return getAttribute(CSSLinkAttributes.HRef).equals(lin.getAttribute(CSSLinkAttributes.HRef));
    }

    /**
     * Returns the stylesheet reference associated with this link.
     *
     * @return the stored reference, or {@code null} when unset
     */
    public CSSReference getLinkedReference() {
        return linkedReference;
    }

    /**
     * Replaces the stylesheet reference stored on the link. The rendered {@code href} is configured separately.
     *
     * @param linkedReference the replacement reference, or {@code null} to clear it
     */
    public void setLinkedReference(CSSReference linkedReference) {
        this.linkedReference = linkedReference;
    }

    /**
     * Reports whether this link is marked as a theme link. Reading a URL containing {@code _theme} also sets the
     *     marker.
     *
     * @return the stored or detected theme flag
     * @throws NullPointerException if the flag is unset and no theme URL is detected
     */
    @JsonIgnore
    public boolean isThemeLink() {
        if (getAttribute(CSSLinkAttributes.HRef) != null
                && getAttribute(CSSLinkAttributes.HRef).contains("_theme")) {
            themeLink = true;
        }

        return themeLink;
    }

    /**
     * Sets the stored theme marker. A later lookup can set it when the URL contains {@code _theme}.
     *
     * @param themeLink the new theme marker
     */
    public void setThemeLink(boolean themeLink) {
        this.themeLink = themeLink;
    }
}
