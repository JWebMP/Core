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
package com.jwebmp.core.htmlbuilder.css.backgrounds;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSSImpl;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.enumarations.Repeats;
import com.jwebmp.core.htmlbuilder.css.image.ImageCSSImpl;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * An updated getBackground CSS Implementation object with the fields
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
@Getter
@Setter
@Accessors(chain = false, fluent = false)
public class BackgroundCSSImpl extends CSSImplementationAdapter<BackgroundCSS, BackgroundCSSImpl> {

    /**
     * @return the configured scrolling mode for {@code background-attachment}, or {@code null} when unset
     * @param backgroundAttachment the scrolling mode for {@code background-attachment}, or {@code null} to clear
     *     this value
     */
    @CSSDetail(cssName = "background-attachment", cssVersion = CSSVersions.CSS21, jsName = "backgroundAttachment")
    private BackgroundAttachments backgroundAttachment;

    /**
     * @return the configured custom color for {@code background-color}, or {@code null} when unset
     * @param backgroundColor the custom color for {@code background-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-color", cssVersion = CSSVersions.CSS21, jsName = "backgroundColor")
    private ColourCSSImpl backgroundColor;

    /**
     * @return the configured named color for {@code background-color}, or {@code null} when unset
     * @param backgroundColor$ the named color for {@code background-color}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-color", cssVersion = CSSVersions.CSS21, jsName = "backgroundColor")
    private ColourNames backgroundColor$;

    /**
     * @return the configured single image for {@code background-image}, or {@code null} when unset
     * @param backgroundImage the single image for {@code background-image}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-image", cssVersion = CSSVersions.CSS21, jsName = "backgroundImage")
    private ImageCSSImpl backgroundImage;

    /**
     * @return the configured array of images for {@code background-image}, or {@code null} when unset
     * @param backgroundImage$ the array of images for {@code background-image}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-image", cssVersion = CSSVersions.CSS21, jsName = "backgroundImage")
    private ImageCSSImpl[] backgroundImage$;

    /**
     * @return the configured keyword for {@code background-position}, or {@code null} when unset
     * @param backgroundPosition the keyword for {@code background-position}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-position", cssVersion = CSSVersions.CSS21, jsName = "backgroundPosition")
    private BackgroundPositions backgroundPosition;

    /**
     * @return the configured tiling mode for {@code background-repeat}, or {@code null} when unset
     * @param backgroundRepeat the tiling mode for {@code background-repeat}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-repeat", cssVersion = CSSVersions.CSS21, jsName = "backgroundRepeat")
    private Repeats backgroundRepeat;

    /**
     * @return the configured layer blending mode for {@code background-blend-mode}, or {@code null} when unset
     * @param backgroundBlendMode the layer blending mode for {@code background-blend-mode}, or {@code null} to
     *     clear this value
     */
    @CSSDetail(cssName = "background-blendmode", cssVersion = CSSVersions.CSS21, jsName = "backgroundBlendmode")
    private BackgroundBlendMode backgroundBlendMode;

    /**
     * @return the configured painting area for {@code background-clip}, or {@code null} when unset
     * @param backgroundClip the painting area for {@code background-clip}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-clip", cssVersion = CSSVersions.CSS21, jsName = "backgroundClip")
    private BackgroundClip backgroundClip;

    /**
     * @return the configured positioning area for {@code background-origin}, or {@code null} when unset
     * @param backgroundOrigin the positioning area for {@code background-origin}, or {@code null} to clear this
     *     value
     */
    @CSSDetail(cssName = "background-origins", cssVersion = CSSVersions.CSS21, jsName = "backgroundOrigins")
    private BackgroundOrigins backgroundOrigin;

    /**
     * @return the configured keyword for {@code background-size}, or {@code null} when unset
     * @param backgroundSize$ the keyword for {@code background-size}, or {@code null} to clear this value
     */
    @CSSDetail(cssName = "background-size", cssVersion = CSSVersions.CSS21, jsName = "backgroundSize")
    private BackgroundSizes backgroundSize$;

    /**
     * @return the configured array of measurements for {@code background-size}, or {@code null} when unset
     * @param backgroundSize the array of measurements for {@code background-size}, or {@code null} to clear this
     *     value
     */
    @CSSDetail(cssName = "background-size", cssVersion = CSSVersions.CSS21, jsName = "backgroundSize")
    private MeasurementCSSImpl[] backgroundSize;

    @CSSDetail(cssName = "background", cssVersion = CSSVersions.CSS21, jsName = "background")
    private BackgroundImpl background;

    /**
     * @return the live configuration for the {@code background} shorthand, initialized on first access
     */
    public BackgroundImpl getBackground() {
        if (background == null) {
            background = new BackgroundImpl();
        }
        return background;
    }

    /**
     * @param background the shorthand configuration to store by reference, or {@code null} to reset it
     */
    public void setBackground(BackgroundImpl background) {
        this.background = background;
    }
}
