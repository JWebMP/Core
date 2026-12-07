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
