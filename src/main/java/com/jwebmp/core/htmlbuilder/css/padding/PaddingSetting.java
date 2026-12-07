package com.jwebmp.core.htmlbuilder.css.padding;

import com.jwebmp.core.base.client.CSSVersions;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSEnumeration;

/**
 * @author MMagon
 * @version 1.0
 * @since 24 Sep 2013
 */
public enum PaddingSetting implements CSSEnumeration<PaddingSetting> {
    /**
     * Sets to auto, use to center items
     */
    Auto,
    /**
     * Inherit from parent
     */
    Inherit,
    /**
     * None
     */
    None,
    /**
     * Sets this field as not set
     */
    Unset;

    /**
     * Returns the JavaScript style expression stored for this CSS enumeration.
     *
     * @return {@code style.padding}
     */
    @Override
    public String getJavascriptSyntax() {
        return "style.padding";
    }

    /**
     * Returns the CSS version assigned to this enumeration by JWebMP.
     *
     * @return {@link CSSVersions#CSS3}
     */
    @Override
    public CSSVersions getCSSVersion() {
        return CSSVersions.CSS3;
    }

    /**
     * Returns the value exposed by the CSS enumeration.
     *
     * @return the enum constant name converted to lowercase
     */
    @Override
    public String getValue() {
        return name().toLowerCase();
    }

    /**
     * Returns the sentinel used to omit a declaration for this enumeration.
     *
     * @return {@link #Unset}
     */
    @Override
    public PaddingSetting getDefault() {
        return Unset;
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
