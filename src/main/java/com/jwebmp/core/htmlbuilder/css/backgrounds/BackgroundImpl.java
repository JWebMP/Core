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
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSSImpl;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.enumarations.Repeats;
import com.jwebmp.core.htmlbuilder.css.image.ImageCSSImpl;
import com.jwebmp.core.htmlbuilder.css.interfaces.CSSShortHand;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import java.util.Arrays;

/**
 * CSS Background Short Hand Object
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class BackgroundImpl extends CSSImplementationAdapter<Background, BackgroundImpl>
        implements CSSShortHand, CSSImplementationClass<Background, BackgroundImpl> {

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

    @CSSDetail(cssName = "background-clip", cssVersion = CSSVersions.CSS21, jsName = "backgroundClip")
    private BackgroundClip backgroundClip;

    @CSSDetail(cssName = "background-origins", cssVersion = CSSVersions.CSS21, jsName = "backgroundOrigins")
    private BackgroundOrigins backgroundOrigin;

    @CSSDetail(cssName = "background-size", cssVersion = CSSVersions.CSS21, jsName = "backgroundSize")
    private MeasurementCSSImpl[] backgroundSize;

    @Override
    public String toString() {
        String output = backgroundColor
                + StaticStrings.STRING_SPACE
                + backgroundColor$
                + StaticStrings.STRING_SPACE
                + backgroundImage
                + StaticStrings.STRING_SPACE
                + backgroundPosition
                + StaticStrings.STRING_SPACE
                + Arrays.toString(backgroundSize)
                + StaticStrings.STRING_SPACE
                + backgroundRepeat
                + StaticStrings.STRING_SPACE
                + backgroundOrigin
                + StaticStrings.STRING_SPACE
                + backgroundClip
                + StaticStrings.STRING_SPACE
                + backgroundAttachment;
        output = output.replaceAll("null", "");
        output = output.trim();
        return output;
    }

    /**
     * @return the configured custom color for the background shorthand, or {@code null} when unset
     */
    public ColourCSSImpl getBackgroundColor() {
        return backgroundColor;
    }

    /**
     * @param backgroundColor the custom color for the background shorthand to store, or {@code null} to clear it
     */
    public void setBackgroundColor(ColourCSSImpl backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * @return the configured named color for the background shorthand, or {@code null} when unset
     */
    public ColourNames getBackgroundColor$() {
        return backgroundColor$;
    }

    /**
     * @param backgroundColor$ the named color for the background shorthand to store, or {@code null} to clear it
     */
    public void setBackgroundColor$(ColourNames backgroundColor$) {
        this.backgroundColor$ = backgroundColor$;
    }

    /**
     * @return the configured single image for the background shorthand, or {@code null} when unset
     */
    public ImageCSSImpl getBackgroundImage() {
        return backgroundImage;
    }

    /**
     * @param backgroundImage the single image for the background shorthand to store, or {@code null} to clear it
     */
    public void setBackgroundImage(ImageCSSImpl backgroundImage) {
        this.backgroundImage = backgroundImage;
    }

    /**
     * @return the configured position keyword for the background shorthand, or {@code null} when unset
     */
    public BackgroundPositions getBackgroundPosition() {
        return backgroundPosition;
    }

    /**
     * @param backgroundPosition the position keyword for the background shorthand to store, or {@code null} to
     *     clear it
     */
    public void setBackgroundPosition(BackgroundPositions backgroundPosition) {
        this.backgroundPosition = backgroundPosition;
    }

    /**
     * @return the configured tiling mode for the background shorthand, or {@code null} when unset
     */
    public Repeats getBackgroundRepeat() {
        return backgroundRepeat;
    }

    /**
     * @param backgroundRepeat the tiling mode for the background shorthand to store, or {@code null} to clear it
     */
    public void setBackgroundRepeat(Repeats backgroundRepeat) {
        this.backgroundRepeat = backgroundRepeat;
    }

    /**
     * @return the configured painting area for the background shorthand, or {@code null} when unset
     */
    public BackgroundClip getBackgroundClip() {
        return backgroundClip;
    }

    /**
     * @param backgroundClip the painting area for the background shorthand to store, or {@code null} to clear it
     */
    public void setBackgroundClip(BackgroundClip backgroundClip) {
        this.backgroundClip = backgroundClip;
    }

    /**
     * @return the configured positioning area for the background shorthand, or {@code null} when unset
     */
    public BackgroundOrigins getBackgroundOrigin() {
        return backgroundOrigin;
    }

    /**
     * @param backgroundOrigin the positioning area for the background shorthand to store, or {@code null} to clear
     *     it
     */
    public void setBackgroundOrigin(BackgroundOrigins backgroundOrigin) {
        this.backgroundOrigin = backgroundOrigin;
    }

    /**
     * @return the configured array of size measurements for the background shorthand, held by reference, or
     *     {@code null} when unset
     */
    public MeasurementCSSImpl[] getBackgroundSize() {
        return backgroundSize;
    }

    /**
     * @param backgroundSize the array of size measurements for the background shorthand, held by reference to
     *     store, or {@code null} to clear it
     */
    public void setBackgroundSize(MeasurementCSSImpl[] backgroundSize) {
        this.backgroundSize = backgroundSize;
    }

    /**
     * @return the configured array of images for the background shorthand, held by reference, or {@code null} when
     *     unset
     */
    public ImageCSSImpl[] getBackgroundImage$() {
        return backgroundImage$;
    }

    /**
     * @param backgroundImage$ the array of images for the background shorthand, held by reference to store, or
     *     {@code null} to clear it
     */
    public void setBackgroundImage$(ImageCSSImpl[] backgroundImage$) {
        this.backgroundImage$ = backgroundImage$;
    }

    /**
     * @return the configured scrolling mode for the background shorthand, or {@code null} when unset
     */
    public BackgroundAttachments getBackgroundAttachment() {
        return backgroundAttachment;
    }

    /**
     * @param backgroundAttachment the scrolling mode for the background shorthand to store, or {@code null} to
     *     clear it
     */
    public void setBackgroundAttachment(BackgroundAttachments backgroundAttachment) {
        this.backgroundAttachment = backgroundAttachment;
    }
}
