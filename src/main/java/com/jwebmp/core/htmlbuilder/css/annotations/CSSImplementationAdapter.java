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
package com.jwebmp.core.htmlbuilder.css.annotations;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import com.guicedee.client.*;
import com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory;

import lombok.extern.java.Log;

import java.lang.annotation.Annotation;
import java.util.Map;
import java.util.logging.Level;

import static tools.jackson.databind.SerializationFeature.*;

/**
 * @param <A>
 * 		The annotation type
 * @param <T>
 * 		The implementation class type
 *
 * @author GedMarc
 * @version 1.0
 * @since Nov 19, 2016
 */
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Log
public class CSSImplementationAdapter<A extends Annotation, T extends CSSImplementationClass<A, T>>
        implements CSSImplementationClass<A, T> {
    /**
     * The properties factory
     */
    private transient CSSPropertiesFactory<A> propertyFactory;

    /**
     * For implementing generic methods on CSS
     */
    public CSSImplementationAdapter() {
        // Nothing Needed
    }

    /**
     * From annotation
     *
     * @param annotation
     * 		The annotation to pull from
     *
     * @return
     */
    @Override
    @SuppressWarnings("unchecked")
    public T fromAnnotation(A annotation) {
        T newInstance = null;
        try {

            Map<StringBuilder, Object> fieldMapping = getPropertyFactory().getCSS(annotation);
            newInstance = (T) getPropertyFactory().getImplementationObject(annotation, fieldMapping);
            return newInstance;
        } catch (Exception ex) {
            log.log(Level.SEVERE, "[Field Populator]-[Failed];[Object]-[" + newInstance + "]", ex);
        }
        return null;
    }

    /**
     * Returns the properties factory
     *
     * @return
     */
    protected CSSPropertiesFactory<A> getPropertyFactory() {
        if (propertyFactory == null) {
            propertyFactory = new CSSPropertiesFactory<>();
        }
        return propertyFactory;
    }

    /**
     * Sets the properties factory
     *
     * @param propertyFactory
     */
    protected void setPropertyFactory(CSSPropertiesFactory<A> propertyFactory) {
        this.propertyFactory = propertyFactory;
    }

    /**
     * Builds the CSS property map from the annotated values in this implementation.
     *
     * @return a newly collected property map
     */
    public Map<StringBuilder, Object> getMap() {
        CSSPropertiesFactory<?> props = new CSSPropertiesFactory<>();
        return props.getCSSProperties(this);
    }

    @Override
    public String toString() {
        try {
            return IGuiceContext.get(ObjectMapper.class)
                    .writer()
                    .withoutFeatures(SerializationFeature.INDENT_OUTPUT)
                    .withoutFeatures(tools.jackson.databind.cfg.EnumFeature.WRITE_ENUMS_USING_TO_STRING)
                    .writeValueAsString(this);
        } catch (Exception e) {
            log.log(Level.SEVERE, "Error in IMPL Object", e);
            return "Can't Render JSON!";
        }
    }
}
