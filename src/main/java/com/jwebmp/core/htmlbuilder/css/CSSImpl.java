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

package com.jwebmp.core.htmlbuilder.css;

import com.jwebmp.core.base.interfaces.*;
import com.jwebmp.core.htmlbuilder.css.animatable.AnimateCSSImpl;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationAdapter;
import com.jwebmp.core.htmlbuilder.css.annotations.CSSImplementationClass;
import com.jwebmp.core.htmlbuilder.css.backgrounds.BackgroundCSSImpl;
import com.jwebmp.core.htmlbuilder.css.borders.BorderCSSImpl;
import com.jwebmp.core.htmlbuilder.css.displays.DisplayCSSImpl;
import com.jwebmp.core.htmlbuilder.css.fonts.FontsCSSImpl;
import com.jwebmp.core.htmlbuilder.css.heightwidth.HeightWidthCSSImpl;
import com.jwebmp.core.htmlbuilder.css.lists.ListCSSImpl;
import com.jwebmp.core.htmlbuilder.css.margins.MarginsCSSImpl;
import com.jwebmp.core.htmlbuilder.css.outline.OutlineCSSImpl;
import com.jwebmp.core.htmlbuilder.css.padding.PaddingCSSImpl;
import com.jwebmp.core.htmlbuilder.css.tables.TableCSSImpl;
import com.jwebmp.core.htmlbuilder.css.text.TextCSSImpl;

import jakarta.validation.constraints.NotNull;

import java.util.HashMap;
import java.util.Map;

/**
 * This class is an object implementation of the CSS Annotations
 * <p>
 *
 * @author GedMarc
 * @since 2012/10/01
 */
public class CSSImpl extends CSSImplementationAdapter<CSS, CSSImpl>
        implements ICSSImpl,
                com.jwebmp.core.htmlbuilder.css.interfaces.ICSSImpl<
                        com.jwebmp.core.htmlbuilder.css.CSS, com.jwebmp.core.htmlbuilder.css.CSSImpl> {

    /**
     * The animation CSS
     */
    private AnimateCSSImpl animatable;
    /**
     * The getBackground css
     */
    private BackgroundCSSImpl background;
    /**
     * The getBorder CSS
     */
    private BorderCSSImpl border;
    /**
     * The getDisplay CSS
     */
    private DisplayCSSImpl display;
    /**
     * The font CSS
     */
    private FontsCSSImpl font;
    /**
     * The getDimensions CSS
     */
    private HeightWidthCSSImpl dimensions;
    /**
     * getList Style CSS
     */
    private ListCSSImpl list;
    /**
     * getMargin CSS
     */
    private MarginsCSSImpl margins;
    /**
     * getOutline CSS
     */
    private OutlineCSSImpl outline;
    /**
     * getPadding CSS
     */
    private PaddingCSSImpl padding;
    /**
     * getTable CSS
     */
    private TableCSSImpl table;
    /**
     * Text CSS
     */
    private TextCSSImpl text;

    /**
     * Construct a new instance
     */
    public CSSImpl() {
        // No need to configure anything on startup
    }

    /**
     * @return a new map of declarations collected from the current property groups
     */
    @Override
    public Map<StringBuilder, Object> getMap() {
        Map<StringBuilder, Object> returnable = new HashMap<>();
        returnable.putAll(getBackground().getMap());
        returnable.putAll(getDimensions().getMap());
        returnable.putAll(getMargins().getMap());
        returnable.putAll(getDisplay().getMap());
        returnable.putAll(getPadding().getMap());
        returnable.putAll(getText().getMap());
        returnable.putAll(getBorder().getMap());
        returnable.putAll(getFont().getMap());
        returnable.putAll(getList().getMap());
        returnable.putAll(getOutline().getMap());
        returnable.putAll(getTable().getMap());
        returnable.putAll(getAnimatable().getMap());
        return returnable;
    }

    /**
     * @return the live configuration for CSS background layers and color, created when unset
     */
    @Override
    public @NotNull BackgroundCSSImpl getBackground() {
        if (background == null) {
            background = new BackgroundCSSImpl();
        }
        return background;
    }

    /**
     * Stores the configuration for CSS background layers and color by reference.
     *
     * @param background the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setBackground(BackgroundCSSImpl background) {
        this.background = background;
    }

    /**
     * @return the live configuration for width, height and sizing limits, created when unset
     */
    @Override
    public @NotNull HeightWidthCSSImpl getDimensions() {
        if (dimensions == null) {
            dimensions = new HeightWidthCSSImpl();
        }
        return dimensions;
    }

    /**
     * @return the live configuration for box margins, created when unset
     */
    @Override
    public @NotNull MarginsCSSImpl getMargins() {
        if (margins == null) {
            margins = new MarginsCSSImpl();
        }
        return margins;
    }

    /**
     * @return the live configuration for layout and display properties, created when unset
     */
    @Override
    public @NotNull DisplayCSSImpl getDisplay() {
        if (display == null) {
            display = new DisplayCSSImpl();
        }
        return display;
    }

    /**
     * @return the live configuration for box padding, created when unset
     */
    @Override
    public @NotNull PaddingCSSImpl getPadding() {
        if (padding == null) {
            padding = new PaddingCSSImpl();
        }
        return padding;
    }

    /**
     * @return the live configuration for text styling properties, created when unset
     */
    @Override
    public @NotNull TextCSSImpl getText() {
        if (text == null) {
            text = new TextCSSImpl();
        }
        return text;
    }

    /**
     * @return the live configuration for box border properties, created when unset
     */
    @Override
    public @NotNull BorderCSSImpl getBorder() {
        if (border == null) {
            border = new BorderCSSImpl();
        }
        return border;
    }

    /**
     * @return the live configuration for font properties, created when unset
     */
    @Override
    public @NotNull FontsCSSImpl getFont() {
        if (font == null) {
            font = new FontsCSSImpl();
        }
        return font;
    }

    /**
     * @return the live configuration for list marker properties, created when unset
     */
    @Override
    public @NotNull ListCSSImpl getList() {
        if (list == null) {
            list = new ListCSSImpl();
        }
        return list;
    }

    /**
     * @return the live configuration for outline properties, created when unset
     */
    @Override
    public @NotNull OutlineCSSImpl getOutline() {
        if (outline == null) {
            outline = new OutlineCSSImpl();
        }
        return outline;
    }

    /**
     * @return the live configuration for table layout and border-spacing properties, created when unset
     */
    @Override
    public @NotNull TableCSSImpl getTable() {
        if (table == null) {
            table = new TableCSSImpl();
        }
        return table;
    }

    /**
     * @return the live configuration for CSS animation properties, created when unset
     */
    @Override
    public @NotNull AnimateCSSImpl getAnimatable() {
        if (animatable == null) {
            animatable = new AnimateCSSImpl();
        }
        return animatable;
    }

    /**
     * Stores the configuration for CSS animation properties by reference.
     *
     * @param animatable the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setAnimatable(AnimateCSSImpl animatable) {
        this.animatable = animatable;
    }

    /**
     * Stores the configuration for table layout and border-spacing properties by reference.
     *
     * @param table the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setTable(TableCSSImpl table) {
        this.table = table;
    }

    /**
     * Stores the configuration for outline properties by reference.
     *
     * @param outline the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setOutline(OutlineCSSImpl outline) {
        this.outline = outline;
    }

    /**
     * Stores the configuration for list marker properties by reference.
     *
     * @param list the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setList(ListCSSImpl list) {
        this.list = list;
    }

    /**
     * Stores the configuration for font properties by reference.
     *
     * @param font the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setFont(FontsCSSImpl font) {
        this.font = font;
    }

    /**
     * Stores the configuration for box border properties by reference.
     *
     * @param border the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setBorder(BorderCSSImpl border) {
        this.border = border;
    }

    /**
     * Stores the configuration for text styling properties by reference.
     *
     * @param text the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setText(TextCSSImpl text) {
        this.text = text;
    }

    /**
     * Stores the configuration for box padding by reference.
     *
     * @param padding the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setPadding(PaddingCSSImpl padding) {
        this.padding = padding;
    }

    /**
     * Stores the configuration for layout and display properties by reference.
     *
     * @param display the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setDisplay(DisplayCSSImpl display) {
        this.display = display;
    }

    /**
     * Stores the configuration for box margins by reference.
     *
     * @param margins the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setMargins(MarginsCSSImpl margins) {
        this.margins = margins;
    }

    /**
     * Stores the configuration for width, height and sizing limits by reference.
     *
     * @param dimensions the replacement configuration, or {@code null} to reset it
     */
    @Override
    public void setDimensions(HeightWidthCSSImpl dimensions) {
        this.dimensions = dimensions;
    }
}
