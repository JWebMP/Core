package com.jwebmp.core.htmlbuilder.css.colours;

import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.base.client.CSSVersions;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

import java.io.Serializable;

/**
 * @author GedMarc
 */
public class ColourHex implements CssColour<ColourHex>, Serializable {

    private String thisHex;

    public ColourHex(String thisHex) {
        if (thisHex.startsWith(StaticStrings.STRING_HASH)) {
            this.thisHex = thisHex;
        } else {
            this.thisHex = StaticStrings.STRING_HASH + thisHex;
        }
    }

    public ColourHex(ColourNames colourName) {
        thisHex = colourName.toString();
    }

    /**
     * This value supplies no JavaScript style member.
     *
     * @throws UnsupportedOperationException whenever called
     */
    @Override
    public String getJavascriptSyntax() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     * This value supplies no CSS version metadata.
     *
     * @throws UnsupportedOperationException whenever called
     */
    @Override
    public CSSVersions getCSSVersion() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     * Returns the value exposed by the CSS enumeration.
     *
     * @return the stored hexadecimal color text
     */
    @Override
    public String getValue() {
        return thisHex;
    }

    /**
     * Creates a new hexadecimal color with the default value.
     *
     * @return a new color containing {@code #ffffff}
     */
    @Override
    public ColourHex getDefault() {
        return new ColourHex("#ffffff");
    }

    /**
     * Replaces the stored hexadecimal color text.
     *
     * @param thisHex the text to store, which may be {@code null}
     */
    public void setThisHex(String thisHex) {
        this.thisHex = thisHex;
    }

    @JsonValue(true)
    @Override
    public String toString() {
        return thisHex;
    }
}
