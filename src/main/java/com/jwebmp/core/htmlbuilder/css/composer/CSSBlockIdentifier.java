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

package com.jwebmp.core.htmlbuilder.css.composer;

import com.jwebmp.core.htmlbuilder.css.enumarations.CSSTypePosition;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;

/**
 * Type of CSS Block Identifier, e.g. class, ID, In-Line, or inherited
 *
 * @author MMagon
 * @version 1.0
 * @since 07 Apr 2013
 */
public enum CSSBlockIdentifier {
    /**
     * #id #firstname Selects the element with id="firstname"
     */
    Id(1.0, StaticStrings.STRING_HASH, CSSTypePosition.Before),
    /**
     * .class .intro Selects all elements with class="intro"
     */
    Class(1.0, StaticStrings.STRING_DOT, CSSTypePosition.Before),
    /**
     * element p Selects all p elements
     */
    Element(1.0, "", CSSTypePosition.Before),
    /**
     * Render the CSS as a style attribute
     */
    Inline(1.0, "", CSSTypePosition.After),
    /**
     * Puts the CSS inside the header. Referenced by tagname.themename
     */
    Theme(1.0, StaticStrings.STRING_DOT, CSSTypePosition.Before),
    ;
    /**
     * Where to place the position
     */
    private final CSSTypePosition cssPosition;
    /**
     * The physical version of this CSS
     */
    private double cssVersion;
    /**
     * The name to represent
     */
    private String cssName;

    /**
     * Constructs a new CSS Render Type
     *
     * @param cssVersion
     * 		The version the CSS Render type works on
     * @param cssName
     * 		The physical display name of the selector
     * @param cssPosition
     * 		Where to place the type
     */
    CSSBlockIdentifier(double cssVersion, String cssName, CSSTypePosition cssPosition) {
        this.cssVersion = cssVersion;
        this.cssName = cssName;
        this.cssPosition = cssPosition;
    }

    /**
     * @return the CSS version number associated with this selector block
     */
    public double getCssVersion() {
        return cssVersion;
    }

    /**
     * @param cssVersion the replacement CSS version metadata for this selector block
     */
    public void setCssVersion(double cssVersion) {
        this.cssVersion = cssVersion;
    }

    /**
     * @return the selector text configured for this CSS block
     */
    public String getCssName() {
        return cssName;
    }

    /**
     * @param cssName the replacement selector text, which may be {@code null}
     */
    public void setCssName(String cssName) {
        this.cssName = cssName;
    }

    /**
     * @return the position of this block in the selector chain
     */
    public CSSTypePosition getCssPosition() {
        return cssPosition;
    }
}
