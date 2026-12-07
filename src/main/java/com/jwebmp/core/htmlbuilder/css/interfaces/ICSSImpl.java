package com.jwebmp.core.htmlbuilder.css.interfaces;

import com.jwebmp.core.htmlbuilder.css.animatable.AnimateCSSImpl;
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

import java.util.Map;

public interface ICSSImpl<A extends java.lang.annotation.Annotation, T extends CSSImplementationClass<A, T>>
        extends CSSImplementationClass<A, T> {
    /**
     * @return a map of CSS declarations collected from the configured property groups
     */
    Map<StringBuilder, Object> getMap();

    /**
     * @return the configuration for CSS background layers and color
     */
    @NotNull
    BackgroundCSSImpl getBackground();

    /**
     * @param background the replacement configuration for CSS background layers and color
     */
    void setBackground(BackgroundCSSImpl background);

    /**
     * @return the configuration for width, height and sizing limits
     */
    @NotNull
    HeightWidthCSSImpl getDimensions();

    /**
     * @return the configuration for box margins
     */
    @NotNull
    MarginsCSSImpl getMargins();

    /**
     * @return the configuration for layout and display properties
     */
    @NotNull
    DisplayCSSImpl getDisplay();

    /**
     * @return the configuration for box padding
     */
    @NotNull
    PaddingCSSImpl getPadding();

    /**
     * @return the configuration for text styling properties
     */
    @NotNull
    TextCSSImpl getText();

    /**
     * @return the configuration for box border properties
     */
    @NotNull
    BorderCSSImpl getBorder();

    /**
     * @return the configuration for font properties
     */
    @NotNull
    FontsCSSImpl getFont();

    /**
     * @return the configuration for list marker properties
     */
    @NotNull
    ListCSSImpl getList();

    /**
     * @return the configuration for outline properties
     */
    @NotNull
    OutlineCSSImpl getOutline();

    /**
     * @return the configuration for table layout and border-spacing properties
     */
    @NotNull
    TableCSSImpl getTable();

    /**
     * @return the configuration for CSS animation properties
     */
    @NotNull
    AnimateCSSImpl getAnimatable();

    /**
     * @param animatable the replacement configuration for CSS animation properties
     */
    void setAnimatable(AnimateCSSImpl animatable);

    /**
     * @param table the replacement configuration for table layout and border-spacing properties
     */
    void setTable(TableCSSImpl table);

    /**
     * @param outline the replacement configuration for outline properties
     */
    void setOutline(OutlineCSSImpl outline);

    /**
     * @param list the replacement configuration for list marker properties
     */
    void setList(ListCSSImpl list);

    /**
     * @param font the replacement configuration for font properties
     */
    void setFont(FontsCSSImpl font);

    /**
     * @param border the replacement configuration for box border properties
     */
    void setBorder(BorderCSSImpl border);

    /**
     * @param text the replacement configuration for text styling properties
     */
    void setText(TextCSSImpl text);

    /**
     * @param padding the replacement configuration for box padding
     */
    void setPadding(PaddingCSSImpl padding);

    /**
     * @param display the replacement configuration for layout and display properties
     */
    void setDisplay(DisplayCSSImpl display);

    /**
     * @param margins the replacement configuration for box margins
     */
    void setMargins(MarginsCSSImpl margins);

    /**
     * @param dimensions the replacement configuration for width, height and sizing limits
     */
    void setDimensions(HeightWidthCSSImpl dimensions);
}
