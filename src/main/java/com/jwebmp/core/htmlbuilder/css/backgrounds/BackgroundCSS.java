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
package com.jwebmp.core.htmlbuilder.css.backgrounds;

import com.jwebmp.core.htmlbuilder.css.enumarations.CSSAnnotationType;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSS;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.enumarations.Repeats;
import com.jwebmp.core.htmlbuilder.css.image.ImageCSS;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSS;

import java.lang.annotation.*;

/**
 * The CSS background properties are used to define the background effects for elements.
 * <p>
 * see http://www.w3schools.com/css/css_background.asp
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
@CSSAnnotationType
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
@Documented
public @interface BackgroundCSS {
    /**
     * The shortcut for Background CSS Files
     *
     * @return
     */
    Background Background() default @Background;

    /**
     * Sets whether a background image is fixed or scrolls with the rest of the page
     *
     * @return
     */
    BackgroundAttachments BackgroundAttachment() default BackgroundAttachments.Unset;

    /**
     * Sets the background Color of an element
     *
     * @return
     */
    ColourCSS BackgroundColor() default @ColourCSS;

    /**
     * Sets the background Color to a colour name
     *
     * @return
     */
    ColourNames BackgroundColor$() default ColourNames.Unset;

    /**
     * Specifies one or more background images for an element
     *
     * @return
     */
    ImageCSS BackgroundImage() default @ImageCSS;

    /**
     * Specifies one or more background images for an element
     *
     * @return
     */
    ImageCSS[] BackgroundImage$() default {};

    /**
     * Specifies the position of a background image
     *
     * @return
     */
    BackgroundPositions BackgroundPosition() default BackgroundPositions.Unset;

    /**
     * Sets how a background image will be repeated
     *
     * @return
     */
    Repeats BackgroundRepeat() default Repeats.Unset;

    /**
     * Specifies the blending mode of each background layer (Color/image)
     *
     * @return
     */
    BackgroundBlendMode BackgroundBlendMode() default BackgroundBlendMode.Unset;

    /**
     * The background-clip property specifies the painting area of the background.
     *
     * @return
     */
    BackgroundClip BackgroundClip() default BackgroundClip.Unset;

    /**
     * The background-origin property specifies where the background image is positioned.
     *
     * @return
     */
    BackgroundOrigins BackgroundOrigin() default BackgroundOrigins.Unset;

    /**
     * The background-size property specifies the size of the background images.
     *
     * @return
     */
    MeasurementCSS[] BackgroundSize() default {};

    /**
     * The background-size property specifies the size of the background images.
     *
     * @return
     */
    BackgroundSizes BackgroundSize$() default BackgroundSizes.Unset;
}
