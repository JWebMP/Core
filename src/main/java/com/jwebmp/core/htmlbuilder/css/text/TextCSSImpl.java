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
package com.jwebmp.core.htmlbuilder.css.text;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.CSSDetail;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSSImpl;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.measurement.MeasurementCSSImpl;

/**
 * All default text properties
 *
 * @author GedMarc
 * @since 18 Jan 2016
 */
public class TextCSSImpl extends CSSImplementationAdapter<TextCSS, TextCSSImpl>
        implements CSSImplementationClass<TextCSS, TextCSSImpl> {

    @CSSDetail(cssName = "color", cssVersion = CSSVersions.CSS21)
    private ColourCSSImpl color;

    @CSSDetail(cssName = "color", cssVersion = CSSVersions.CSS21)
    private ColourNames color$;

    @CSSDetail(cssName = "direction", cssVersion = CSSVersions.CSS21)
    private TextDirections direction;

    @CSSDetail(cssName = "letter-spacing", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl letterSpacing;

    @CSSDetail(cssName = "line-height", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl lineHeight;

    @CSSDetail(cssName = "text-align", cssVersion = CSSVersions.CSS21)
    private TextAlignments textAlign;

    @CSSDetail(cssName = "text-decoration", cssVersion = CSSVersions.CSS21)
    private TextDecorations textDecoration;

    @CSSDetail(cssName = "text-indent", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl textIndent;

    @CSSDetail(cssName = "text-transform", cssVersion = CSSVersions.CSS21)
    private TextTransforms textTransform;

    @CSSDetail(cssName = "unicode-bidi", cssVersion = CSSVersions.CSS21)
    private UnicodeBidis unicodeBidi;

    @CSSDetail(cssName = "vertical-align", cssVersion = CSSVersions.CSS21)
    private VerticalAlignments verticalAlign;

    @CSSDetail(cssName = "white-space", cssVersion = CSSVersions.CSS21)
    private WhiteSpacing whiteSpace;

    @CSSDetail(cssName = "word-spacing", cssVersion = CSSVersions.CSS21)
    private MeasurementCSSImpl wordSpacing;

    /**
     * Constructs a new instance of text css
     */
    public TextCSSImpl() {
        // Nothing needed here
    }

    /**
     * @return the configured custom foreground color, or {@code null} when unset
     */
    public ColourCSSImpl getColour() {
        return color;
    }

    /**
     * @return the configured named foreground color, or {@code null} when unset
     */
    public ColourNames getColour$() {
        return color$;
    }

    /**
     * @return the configured base inline text direction, or {@code null} when unset
     */
    public TextDirections getDirection() {
        return direction;
    }

    /**
     * @param Direction the base inline text direction to store, or {@code null} to clear it
     */
    public void setDirection(TextDirections Direction) {
        direction = Direction;
    }

    /**
     * @return the configured spacing adjustment between letters, or {@code null} when unset
     */
    public MeasurementCSSImpl getLetterSpacing() {
        return letterSpacing;
    }

    /**
     * @param letterSpacing the spacing adjustment between letters to store, or {@code null} to clear it
     */
    public void setLetterSpacing(MeasurementCSSImpl letterSpacing) {
        this.letterSpacing = letterSpacing;
    }

    /**
     * @return the configured height of the line box, or {@code null} when unset
     */
    public MeasurementCSSImpl getLineHeight() {
        return lineHeight;
    }

    /**
     * @param lineHeight the height of the line box to store, or {@code null} to clear it
     */
    public void setLineHeight(MeasurementCSSImpl lineHeight) {
        this.lineHeight = lineHeight;
    }

    /**
     * @return the configured inline alignment within the line box, or {@code null} when unset
     */
    public TextAlignments getTextAlign() {
        return textAlign;
    }

    /**
     * @param textAlign the inline alignment within the line box to store, or {@code null} to clear it
     */
    public void setTextAlign(TextAlignments textAlign) {
        this.textAlign = textAlign;
    }

    /**
     * @return the configured text decoration mode, or {@code null} when unset
     */
    public TextDecorations getTextDecoration() {
        return textDecoration;
    }

    /**
     * @param textDecoration the text decoration mode to store, or {@code null} to clear it
     */
    public void setTextDecoration(TextDecorations textDecoration) {
        this.textDecoration = textDecoration;
    }

    /**
     * @return the configured measurement for the first line's indentation, or {@code null} when unset
     */
    public MeasurementCSSImpl getTextIndent() {
        return textIndent;
    }

    /**
     * @param textIndent the measurement for the first line's indentation to store, or {@code null} to clear it
     */
    public void setTextIndent(MeasurementCSSImpl textIndent) {
        this.textIndent = textIndent;
    }

    /**
     * @return the configured letter-case transformation, or {@code null} when unset
     */
    public TextTransforms getTextTransform() {
        return textTransform;
    }

    /**
     * @param textTransform the letter-case transformation to store, or {@code null} to clear it
     */
    public void setTextTransform(TextTransforms textTransform) {
        this.textTransform = textTransform;
    }

    /**
     * @return the configured bidirectional text handling mode, or {@code null} when unset
     */
    public UnicodeBidis getUnicodeBidi() {
        return unicodeBidi;
    }

    /**
     * @param unicodeBidi the bidirectional text handling mode to store, or {@code null} to clear it
     */
    public void setUnicodeBidi(UnicodeBidis unicodeBidi) {
        this.unicodeBidi = unicodeBidi;
    }

    /**
     * @return the configured vertical alignment keyword, or {@code null} when unset
     */
    public VerticalAlignments getVerticalAlign() {
        return verticalAlign;
    }

    /**
     * @param verticalAlign the vertical alignment keyword to store, or {@code null} to clear it
     */
    public void setVerticalAlign(VerticalAlignments verticalAlign) {
        this.verticalAlign = verticalAlign;
    }

    /**
     * @return the configured white-space and wrapping mode, or {@code null} when unset
     */
    public WhiteSpacing getWhiteSpace() {
        return whiteSpace;
    }

    /**
     * @param whiteSpace the white-space and wrapping mode to store, or {@code null} to clear it
     */
    public void setWhiteSpace(WhiteSpacing whiteSpace) {
        this.whiteSpace = whiteSpace;
    }

    /**
     * @return the configured spacing adjustment between words, or {@code null} when unset
     */
    public MeasurementCSSImpl getWordSpacing() {
        return wordSpacing;
    }

    /**
     * @param wordSpacing the spacing adjustment between words to store, or {@code null} to clear it
     */
    public void setWordSpacing(MeasurementCSSImpl wordSpacing) {
        this.wordSpacing = wordSpacing;
    }

    /**
     * @param Color the custom foreground color to store, or {@code null} to clear it
     */
    public void setColor(ColourCSSImpl Color) {
        color = Color;
    }

    /**
     * @param Color$ the named foreground color to store, or {@code null} to clear it
     */
    public void setColor$(ColourNames Color$) {
        color$ = Color$;
    }
}
