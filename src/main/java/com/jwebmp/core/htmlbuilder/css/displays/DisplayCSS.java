/*
 * Copyright (C) 2016 GedMarc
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
package com.jwebmp.core.htmlbuilder.css.displays;

import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSS;

import java.lang.annotation.*;

/**
 * The display property is the most important CSS property for controlling layout.
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
@Target({
    ElementType.FIELD,
    ElementType.TYPE,
    ElementType.LOCAL_VARIABLE,
    ElementType.PACKAGE,
    ElementType.METHOD,
    ElementType.TYPE_PARAMETER,
    ElementType.TYPE_USE
})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@CSSAnnotationType
@Documented
public @interface DisplayCSS {

    /**
     * Sets the Display Format
     * The display Property
     * <p>
     * The display property specifies if/how an element is displayed.
     * <p>
     * Every HTML element has a default display value depending on what type of element it is. The default display value for most elements is block or inline.
     * Block-level Elements
     * <p>
     * A block-level element always starts on a new line and takes up the full width available (stretches out to the left and right as far as it can).
     * The &lt;div&gt; element is a block-level element.
     * <p>
     * Examples of block-level elements:
     * <p>
     * &lt;div&gt;
     * &lt;h1&gt; - &lt;h6&gt;
     * <p>
     * &lt;form&gt;
     * &lt;header&gt;
     * &lt;footer&gt;
     * &lt;section&gt;
     * <p>
     * Inline Elements
     * <p>
     * An inline element does not start on a new line and only takes up as much width as necessary.
     * <p>
     * This is an inline &lt;span&gt; element inside a paragraph.
     * <p>
     * Examples of inline elements:
     * <p>
     * &lt;span&gt;
     * &lt;a&gt;
     * &lt;img&gt;
     *
     * @return
     */
    Displays Display() default Displays.Unset;

    /**
     * The mouse cursor
     *
     * @return
     */
    Cursors Cursor() default Cursors.Unset;

    /**
     * Sets the overflow
     *
     * @return
     */
    Overflows Overflow() default Overflows.Unset;

    /**
     * Sets the Overflow for Horizontal
     *
     * @return
     */
    Overflows OverflowX() default Overflows.Unset;

    /**
     * Sets the Overflow for Vertical
     *
     * @return
     */
    Overflows OverflowY() default Overflows.Unset;

    /**
     * Sets the Position to apply
     *
     * @return
     */
    Positions Position() default Positions.Unset;

    /**
     * Sets how an object must float
     *
     * @return
     */
    Floats FloatProperty() default com.jwebmp.core.htmlbuilder.css.displays.Floats.Unset;

    /**
     * Sets the Z-Index of the component
     *
     * @return
     */
    MeasurementCSS ZIndex() default @MeasurementCSS;

    /**
     * Sets the bottom margin edge for a positioned box
     *
     * @return
     */
    MeasurementCSS Bottom() default @MeasurementCSS;

    /**
     * Sets the bottom margin edge for a positioned box
     *
     * @return
     */
    MeasurementCSS Left() default @MeasurementCSS;

    /**
     * Sets the bottom margin edge for a positioned box
     *
     * @return
     */
    MeasurementCSS Right() default @MeasurementCSS;

    /**
     * Sets the bottom margin edge for a positioned box
     *
     * @return
     */
    MeasurementCSS Top() default @MeasurementCSS;
}
