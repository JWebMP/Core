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

import com.jwebmp.core.base.ComponentHTMLBase;
import com.jwebmp.core.base.client.HTMLVersions;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

import jakarta.validation.constraints.NotNull;
import java.util.Objects;

/**
 * Renders the document type declaration selected by the configured HTML version. Place the declaration ahead of
 * the root document element.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/syntax.html#the-doctype">HTML Living Standard</a>
 * @author MMagon
 * @version 1.0
 * @since 2014/10/26
 */
public class DocumentType<J extends DocumentType<J>> extends ComponentHTMLBase<GlobalFeatures, GlobalEvents, J>
        implements NoNewLineForRawText {

    private final HTMLVersions clientHtmlVersion;

    /**
     * Constructs a new document type for the HTML Component
     *
     * @param clientHtmlVersion
     * 		The browser HTML version to render for, usually the clients. This gets set by the JWebSwing Servlet.
     */
    public DocumentType(HTMLVersions clientHtmlVersion) {
        super(ComponentTypes.Feature);
        this.clientHtmlVersion = clientHtmlVersion;
    }

    /**
     * Method for the attribute handling, Empty in the HTML base
     *
     * @param sb
     * 		The string builder to append attributes to
     *
     * @return A complete string for the attribute
     */
    @Override
    protected @NotNull StringBuilder renderAttributes(StringBuilder sb) {
        return new StringBuilder();
    }

    @Override
    protected StringBuilder renderOptions(StringBuilder sb) {
        return sb;
    }

    /**
     * Renders the DTD Clause
     *
     * @param outputHtml
     *
     * @return
     */
    @Override
    @NotNull
    public String toString(boolean outputHtml) {
        return toString();
    }

    /**
     * Renders the DTD clause
     *
     * @return
     */
    @Override
    public String toString() {
        return (clientHtmlVersion.getDtd());
    }

    /**
     * Renders the DTD Clause
     *
     * @param tabCount
     *
     * @return
     */
    @Override
    @NotNull
    public String toString(Integer tabCount) {
        return toString();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this);
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    /**
     * Returns the connected client browser version
     * <p>
     *
     * @return The HTML version that the client browser is running
     */
    public HTMLVersions getClientHtmlVersion() {
        return clientHtmlVersion;
    }
}
