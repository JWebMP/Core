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
