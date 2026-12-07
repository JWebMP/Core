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
