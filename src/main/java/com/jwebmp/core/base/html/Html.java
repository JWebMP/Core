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

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.core.Component;
import com.jwebmp.core.base.client.Browsers;
import com.jwebmp.core.base.client.HTMLVersions;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.html.interfaces.HTMLFeatures;
import com.jwebmp.core.base.html.interfaces.NoClassAttribute;
import com.jwebmp.core.base.html.interfaces.NoIDTag;
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.HtmlChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.base.servlets.enumarations.DevelopmentEnvironments;
import com.jwebmp.core.services.IBody;
import com.jwebmp.core.services.IHead;
import com.jwebmp.core.services.IHtml;
import jakarta.validation.constraints.NotNull;

/**
 * The base HTML Component.<p>
 * <p>
 * Reference via the page.<p>
 * <p>
 * Definition and Usage<p>
 * <p>
 * The &lt;html;&gt; tag tells the browser that this is an HTML document.<p>
 * <p>
 * The &lt;html;&gt; tag represents the root of an HTML document.<p>
 * <p>
 * The &lt;html;&gt; tag is the container for all other HTML elements (except for the &lt;!DOCTYPE&gt; tag)
 * .<p>
 * <p>
 * Browser Support Element &lt;html;&gt; Yes Yes Yes Yes Yes<p>
 * <p>
 * Differences Between HTML 4.01 and HTML5<p>
 * <p>
 * HTML5 has added a new attribute: manifest. Differences Between HTML and XHTML<p>
 * <p>
 * The xmlns attribute is required in XHTML, but is invalid in HTML.<p>
 * <p>
 * However, the HTML validator at http://w3.org does not complain when the xmlns attribute is missing in an XHTML document. ,
 * <p>
 * <p>
 * This is because the namespace "xmlns=http://www.w3.org/1999/xhtml" is<p>
 * <p>
 * default, and will be added to the &lt;html;&gt; tag even if you do not include it.<p>
 * <p>
 *
 * @param <J>
 * @author GedMarc
 * @since right from the start, 2007 with radio on live
 */
public abstract class Html<C extends HtmlChildren, J extends Html<C, J>>
        extends Component<C, NoAttributes, HTMLFeatures, NoEvents, J>
        implements NoIDTag, NoClassAttribute, IHtml<C, J> {
    /**
     * The head object
     */
    private Head<?> head;

    @JsonProperty("runningEnvironment")
    private DevelopmentEnvironments runningEnvironment = DevelopmentEnvironments.Development;
    /**
     * The body object
     */
    private Body<?, ?> body;
    /**
     * The HTML Version the page
     */
    @SuppressWarnings("FieldMayBeFinal")
    private HTMLVersions htmlVersion;
    /*
     * The current browser of the render
     */
    @JsonIgnore
    private Browsers browser;

    /**
     * Constructs a new HTML Tag with I.E. 10 support
     */
    public Html() {
        this(Browsers.Edge);
    }

    /**
     * Constructs a new HTML Tag with a HTML Version. This supplies the most wanted HTML Version, and CSS Support. When measured the HTML
     * Version
     * <p>
     *
     * @param browser The minimum browser to support. Please don't choose IE5.5, or even 7 for that matter, You're making life difficult.
     */
    public Html(Browsers browser) {
        super(ComponentTypes.Html);
        htmlVersion = browser.getHtmlVersion();
        setHead(new Head<>());
    }

    /**
     * Renders the DocType for the HTML
     * <p>
     *
     * @return The associated DocType for the HTML Document
     */
    @Override
    protected StringBuilder renderBeforeTag() {
        StringBuilder sb = new StringBuilder();
        sb.append(getBrowser().getHtmlVersion().getDtd()).append(getNewLine());
        return sb;
    }

    /**
     * Returns the document's body, creating a default body if none is assigned.
     *
     * @return the current body component
     */
    @Override
    public IComponentHierarchyBase<BodyChildren, ?> getBody() {
        if (body == null) {
            body = new Body<>();
        }
        return body;
    }

    /**
     * Returns the browser set for markup rendering, assigning {@link Browsers#Firefox19} if unset.
     *
     * @return the configured browser
     */
    @Override
    public Browsers getBrowser() {
        if (browser == null) {
            browser = Browsers.Firefox19;
        }
        return browser;
    }

    /**
     * Sets the browser used to select the rendered document type.
     *
     * @param browser the target browser, or {@code null} to restore the default on the next lookup
     * @return this HTML component
     */
    @Override
    public @org.jspecify.annotations.NonNull J setBrowser(Browsers browser) {
        this.browser = browser;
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

    /**
     * Returns a valid HTML Version
     * <p>
     *
     * @return Browser
     */
    @Override
    public HTMLVersions getHtmlVersion() {
        return htmlVersion;
    }

    /**
     * Returns the currently set running environment
     * <p>
     *
     * @return The current Environment.
     */
    @Override
    public DevelopmentEnvironments getRunningEnvironment() {
        return runningEnvironment;
    }

    /**
     * Stores the environment setting on this document.
     *
     * @param runningEnvironmentSetting the value to store, which may be {@code null}
     * @return this HTML component
     */
    @SuppressWarnings("unchecked")
    @Override
    public @NotNull J setRunningEnvironment(DevelopmentEnvironments runningEnvironmentSetting) {
        runningEnvironment = runningEnvironmentSetting;
        return (J) this;
    }

    /**
     * Returns the document metadata container, creating a default head if none is assigned.
     *
     * @return the current head component
     */
    @Override
    public Head<?> getHead() {
        if (head == null) {
            setHead(new Head<>());
        }
        return head;
    }

    /**
     * Replaces the document's body component.
     *
     * @param body the Core body, or {@code null} to create a default on the next lookup
     * @return this HTML component
     * @throws ClassCastException if a non-null argument is not a Core body
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setBody(IBody<?, ?> body) {
        this.body = (Body<?, ?>) body;
        return (J) this;
    }

    /**
     * Replaces the document metadata container.
     *
     * @param head the Core head, or {@code null} to create a default on the next lookup
     * @return this HTML component
     * @throws ClassCastException if a non-null argument is not a Core head
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setHead(IHead head) {
        this.head = (Head<?>) head;
        return (J) this;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            add((C) head);
            add((C) body);
        }
        super.init();
    }
}
