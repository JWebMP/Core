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
package com.jwebmp.core.base.html;

import com.jwebmp.core.Component;
import com.jwebmp.core.base.html.attributes.IFrameAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code iframe} that embeds a document. Use {@code src} for the document URL, {@code name}
 * for link targets, and {@code width} and {@code height} for its dimensions.
 *
 * @param <J> the concrete component type used by fluent methods
 * @see <a href="https://html.spec.whatwg.org/multipage/iframe-embed-object.html#the-iframe-element">HTML Living Standard</a>
 * @author GedMarc
 */
public class IFrame<J extends IFrame<J>>
        extends Component<IComponentHierarchyBase<?, ?>, IFrameAttributes, GlobalFeatures, GlobalEvents, J> {
    /**
     * Constructs a new IFrame
     */
    public IFrame() {
        super(ComponentTypes.IFrame);
    }

    /**
     * Constructs a new IFrame
     * <p>
     *
     * @param URL
     * 		The source URL to utilize
     * @param name
     * 		The name of the IFrame. Used for Targets
     * @param widthInPixels
     * 		The width in Pixels of the IFrame
     * @param heightInPixels
     * 		The height in Pixels of the IFrame
     */
    public IFrame(String URL, String name, int widthInPixels, int heightInPixels) {
        super(ComponentTypes.IFrame);
        addAttribute(IFrameAttributes.Name, name);
        addAttribute(IFrameAttributes.Src, URL);
        addAttribute(IFrameAttributes.Width, widthInPixels);
        addAttribute(IFrameAttributes.Height, heightInPixels);
        setTiny(true);
    }

    /**
     * @return the HTML {@code src} value, or the empty string when unset
     */
    public String getURL() {
        return getAttribute(IFrameAttributes.Src);
    }

    /**
     * @param URL the frame's document URL to render as {@code src}
     * @see <a href="https://html.spec.whatwg.org/multipage/iframe-embed-object.html#attr-iframe-src">HTML iframe src attribute</a>
     */
    public void setURL(String URL) {
        addAttribute(IFrameAttributes.Src, URL);
    }

    /**
     * @return the browsing context name, or the empty string when unset
     */
    public String getFrameName() {
        return getAttribute(IFrameAttributes.Name);
    }

    /**
     * @param frameName the browsing context name that links and forms can target
     */
    public void setFrameName(String frameName) {
        addAttribute(IFrameAttributes.Name, frameName);
    }

    /**
     * @return the configured HTML width in CSS pixels
     * @throws NumberFormatException if the width is unset or cannot be parsed as an integer
     */
    public int getWidthInPixels() {
        return Integer.parseInt(getAttribute(IFrameAttributes.Width));
    }

    /**
     * @param widthInPixels the nonnegative HTML width in CSS pixels
     */
    public void setWidthInPixels(int widthInPixels) {
        addAttribute(IFrameAttributes.Width, widthInPixels);
    }

    /**
     * @return the configured HTML height in CSS pixels
     * @throws NumberFormatException if the height is unset or cannot be parsed as an integer
     */
    public int getHeightInPixles() {
        return Integer.parseInt(getAttribute(IFrameAttributes.Height));
    }

    /**
     * @param heightInPixles the nonnegative HTML height in CSS pixels
     */
    public void setHeightInPixles(int heightInPixles) {
        addAttribute(IFrameAttributes.Height, heightInPixles);
    }

    /**
     * Sets the raw text inside the iframe element for legacy markup.
     *
     * @param text the content to place between the iframe tags
     */
    public void setUnsupportedText(String text) {
        setText(text);
    }
}
