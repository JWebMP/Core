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

/**
 * An updated getBackground CSS Implementation object with the fields
 *
 * @author GedMarc
 * @since 17 Jan 2016
 */
public class BackgroundCSSImpl extends CSSImplementationAdapter<BackgroundCSS, BackgroundCSSImpl> {

    @CSSDetail(cssName = "background-attachment", cssVersion = CSSVersions.CSS21, jsName = "backgroundAttachment")
    private BackgroundAttachments backgroundAttachment;

    @CSSDetail(cssName = "background-color", cssVersion = CSSVersions.CSS21, jsName = "backgroundColor")
    private ColourCSSImpl backgroundColor;

    @CSSDetail(cssName = "background-color", cssVersion = CSSVersions.CSS21, jsName = "backgroundColor")
    private ColourNames backgroundColor$;

    @CSSDetail(cssName = "background-image", cssVersion = CSSVersions.CSS21, jsName = "backgroundImage")
    private ImageCSSImpl backgroundImage;

    @CSSDetail(cssName = "background-image", cssVersion = CSSVersions.CSS21, jsName = "backgroundImage")
    private ImageCSSImpl[] backgroundImage$;

    @CSSDetail(cssName = "background-position", cssVersion = CSSVersions.CSS21, jsName = "backgroundPosition")
    private BackgroundPositions backgroundPosition;

    @CSSDetail(cssName = "background-repeat", cssVersion = CSSVersions.CSS21, jsName = "backgroundRepeat")
    private Repeats backgroundRepeat;

    @CSSDetail(cssName = "background-blendmode", cssVersion = CSSVersions.CSS21, jsName = "backgroundBlendmode")
    private BackgroundBlendMode backgroundBlendMode;

    @CSSDetail(cssName = "background-clip", cssVersion = CSSVersions.CSS21, jsName = "backgroundClip")
    private BackgroundClip backgroundClip;

    @CSSDetail(cssName = "background-origins", cssVersion = CSSVersions.CSS21, jsName = "backgroundOrigins")
    private BackgroundOrigins backgroundOrigin;

    @CSSDetail(cssName = "background-size", cssVersion = CSSVersions.CSS21, jsName = "backgroundSize")
    private BackgroundSizes backgroundSize$;

    @CSSDetail(cssName = "background-size", cssVersion = CSSVersions.CSS21, jsName = "backgroundSize")
    private MeasurementCSSImpl[] backgroundSize;

    @CSSDetail(cssName = "background", cssVersion = CSSVersions.CSS21, jsName = "background")
    private BackgroundImpl background;

    /**
     * @return the configured custom color for {@code background-color}, or {@code null} when unset
     */
    public ColourCSSImpl getBackgroundColor() {
        return backgroundColor;
    }

    /**
     * @param backgroundColor the custom color for {@code background-color}, or {@code null} to clear this value
     */
    public void setBackgroundColor(ColourCSSImpl backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * @return the configured named color for {@code background-color}, or {@code null} when unset
     */
    public ColourNames getBackgroundColor$() {
        return backgroundColor$;
    }

    /**
     * @param backgroundColor$ the named color for {@code background-color}, or {@code null} to clear this value
     */
    public void setBackgroundColor$(ColourNames backgroundColor$) {
        this.backgroundColor$ = backgroundColor$;
    }

    /**
     * @return the configured single image for {@code background-image}, or {@code null} when unset
     */
    public ImageCSSImpl getBackgroundImage() {
        return backgroundImage;
    }

    /**
     * @param backgroundImage the single image for {@code background-image}, or {@code null} to clear this value
     */
    public void setBackgroundImage(ImageCSSImpl backgroundImage) {
        this.backgroundImage = backgroundImage;
    }

    /**
     * @return the configured keyword for {@code background-position}, or {@code null} when unset
     */
    public BackgroundPositions getBackgroundPosition() {
        return backgroundPosition;
    }

    /**
     * @param backgroundPosition the keyword for {@code background-position}, or {@code null} to clear this value
     */
    public void setBackgroundPosition(BackgroundPositions backgroundPosition) {
        this.backgroundPosition = backgroundPosition;
    }

    /**
     * @return the configured tiling mode for {@code background-repeat}, or {@code null} when unset
     */
    public Repeats getBackgroundRepeat() {
        return backgroundRepeat;
    }

    /**
     * @param backgroundRepeat the tiling mode for {@code background-repeat}, or {@code null} to clear this value
     */
    public void setBackgroundRepeat(Repeats backgroundRepeat) {
        this.backgroundRepeat = backgroundRepeat;
    }

    /**
     * @return the configured layer blending mode for {@code background-blend-mode}, or {@code null} when unset
     */
    public BackgroundBlendMode getBackgroundBlendMode() {
        return backgroundBlendMode;
    }

    /**
     * @param backgroundBlendMode the layer blending mode for {@code background-blend-mode}, or {@code null} to
     *     clear this value
     */
    public void setBackgroundBlendMode(BackgroundBlendMode backgroundBlendMode) {
        this.backgroundBlendMode = backgroundBlendMode;
    }

    /**
     * @return the configured painting area for {@code background-clip}, or {@code null} when unset
     */
    public BackgroundClip getBackgroundClip() {
        return backgroundClip;
    }

    /**
     * @param backgroundClip the painting area for {@code background-clip}, or {@code null} to clear this value
     */
    public void setBackgroundClip(BackgroundClip backgroundClip) {
        this.backgroundClip = backgroundClip;
    }

    /**
     * @return the configured positioning area for {@code background-origin}, or {@code null} when unset
     */
    public BackgroundOrigins getBackgroundOrigin() {
        return backgroundOrigin;
    }

    /**
     * @param backgroundOrigin the positioning area for {@code background-origin}, or {@code null} to clear this
     *     value
     */
    public void setBackgroundOrigin(BackgroundOrigins backgroundOrigin) {
        this.backgroundOrigin = backgroundOrigin;
    }

    /**
     * @return the configured array of measurements for {@code background-size}, or {@code null} when unset
     */
    public MeasurementCSSImpl[] getBackgroundSize() {
        return backgroundSize;
    }

    /**
     * Stores the supplied array by reference.
     *
     * @param backgroundSize the array of measurements for {@code background-size}, or {@code null} to clear this
     *     value
     */
    public void setBackgroundSize(MeasurementCSSImpl[] backgroundSize) {
        this.backgroundSize = backgroundSize;
    }

    /**
     * @return the configured keyword for {@code background-size}, or {@code null} when unset
     */
    public BackgroundSizes getBackgroundSize$() {
        return backgroundSize$;
    }

    /**
     * @param backgroundSize$ the keyword for {@code background-size}, or {@code null} to clear this value
     */
    public void setBackgroundSize$(BackgroundSizes backgroundSize$) {
        this.backgroundSize$ = backgroundSize$;
    }

    /**
     * @return the configured array of images for {@code background-image}, or {@code null} when unset
     */
    public ImageCSSImpl[] getBackgroundImage$() {
        return backgroundImage$;
    }

    /**
     * Stores the supplied array by reference.
     *
     * @param backgroundImage$ the array of images for {@code background-image}, or {@code null} to clear this
     *     value
     */
    public void setBackgroundImage$(ImageCSSImpl[] backgroundImage$) {
        this.backgroundImage$ = backgroundImage$;
    }

    /**
     * @return the configured scrolling mode for {@code background-attachment}, or {@code null} when unset
     */
    public BackgroundAttachments getBackgroundAttachment() {
        return backgroundAttachment;
    }

    /**
     * @param backgroundAttachment the scrolling mode for {@code background-attachment}, or {@code null} to clear
     *     this value
     */
    public void setBackgroundAttachment(BackgroundAttachments backgroundAttachment) {
        this.backgroundAttachment = backgroundAttachment;
    }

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
