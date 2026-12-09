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

import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.html.attributes.MetaAttributes;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.html.interfaces.children.HeadChildren;
import com.jwebmp.core.base.html.interfaces.children.NoChildren;
import com.jwebmp.core.base.html.interfaces.events.NoEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import jakarta.validation.constraints.NotNull;
import lombok.extern.java.Log;

import java.util.logging.Level;

/**
 * Renders an HTML {@code meta} element. Supplies document metadata through attributes such as {@code name} and
 * {@code content}, {@code charset}, or {@code http-equiv}.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/semantics.html#the-meta-element">HTML Living Standard</a>
 * @author MMagon
 * @version 1.0
 * @since 2013/11/12
 */
@Log
public class Meta extends ComponentHierarchyBase<NoChildren, MetaAttributes, NoFeatures, NoEvents, Meta>
        implements NoIDTag, NoClosingTag, HeadChildren, NoClassAttribute, NoNewLineBeforeClosingTag {

    /**
     * Constructs an empty Meta tag
     */
    public Meta() {
        super(ComponentTypes.Metadata);
    }

    /**
     * Creates a Meta tag of HTTP Equiv with the custom name
     *
     * @param httpEquivName
     */
    public Meta(String httpEquivName) {
        super(ComponentTypes.Metadata);
        addAttribute(MetaAttributes.Http_Equiv, httpEquivName);
    }

    /**
     * Constructs a Meta tag
     *
     * @param field The MetaData tag to generate
     * @param value doh
     */
    public Meta(MetadataFields field, String value) {
        super(ComponentTypes.Metadata);
        switch (field) {
            case Charset: {
                addAttribute(MetaAttributes.Charset, value);
                break;
            }
            case http_equiv:
            case XUACompatible: {
                addAttribute(MetaAttributes.Http_Equiv, MetadataFields.http_equiv.getDataNameField());
                addAttribute(MetaAttributes.Http_Equiv, value);
                break;
            }
            case Author: {
                addAttribute(MetaAttributes.Content, value);
                addAttribute(MetaAttributes.Name, MetadataFields.Author.getDataNameField());
                break;
            }
            case Description: {
                addAttribute(MetaAttributes.Content, value);
                addAttribute(MetaAttributes.Name, MetadataFields.Description.getDataNameField());
                break;
            }
            case ViewPort: {
                addAttribute(MetaAttributes.Content, value);
                addAttribute(MetaAttributes.Name, MetadataFields.ViewPort.getDataNameField());
                break;
            }
            case Keywords: {
                addAttribute(MetaAttributes.Content, value);
                addAttribute(MetaAttributes.Name, MetadataFields.Keywords.getDataNameField());
                break;
            }
            default: {
                break;
            }
        }
        if (field == MetadataFields.http_equiv) {
            addAttribute(MetaAttributes.Http_Equiv, field.getDataNameField());
        } else if (field != MetadataFields.Charset) {
            addAttribute(MetaAttributes.Name, field.getDataNameField());
        }
        if (field != MetadataFields.Charset) {
            addAttribute(MetaAttributes.Content, value);
        }
        setTiny(true);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Meta) {
            Meta m = (Meta) o;
            return getAttributes().entrySet().equals(m.getAttributes().entrySet());
        }
        return false;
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
        try {
            if (getPage().getHtmlVersion().name().startsWith("X")) {
                setInlineClosingTag(true);
            }
        } catch (Exception e) {
            Meta.log.log(
                    Level.FINE,
                    "Unable to determine whether XHTML or HTML. Will still render correctly, just not W3 Compliant.",
                    e);
        }
    }

    /**
     * A set list of fields available to the Meta tag
     */
    public enum MetadataFields {
        Application_Name("application-name"),
        Generator("generator"),
        Charset("charset"),
        Author("author"),
        Keywords("keywords"),
        Description("description"),
        ViewPort("viewport"),
        http_equiv("http-equiv"),
        XUACompatible("X-UA-Compatible"),
        Name("name");

        private String dataNameField;

        /**
         * Doh
         *
         * @param dataNameField
         */
        MetadataFields(String dataNameField) {
            this.dataNameField = dataNameField;
        }

        /**
         * Returns the configured name for this metadata field.
         *
         * @return the stored name used in the meta element
         */
        public String getDataNameField() {
            return dataNameField;
        }

        /**
         * Sets this fields dataset name Useful.
         *
         * @param dataNameField The name to set the field
         */
        public void setDataNameField(String dataNameField) {
            this.dataNameField = dataNameField;
        }
    }

    /**
     * Returns the priority used to order this element within the page metadata.
     *
     * @return 0 for charset, 3 for viewport, {@code Integer.MAX_VALUE - 2} for content security policy, or the
     *     inherited order for other metadata
     */
    @Override
    public @NotNull Integer getSortOrder() {
        if (getAttributes().containsKey("charset")) {
            return 0;
        }

        if (getAttributes().containsValue("viewport")) {
            return 3;
        }

        if (getAttributes().containsValue("Content-Security-Policy")) {
            return Integer.MAX_VALUE - 2;
        }

        return super.getSortOrder();
    }
}
