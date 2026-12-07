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
import com.jwebmp.core.base.html.attributes.AudioAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.html.interfaces.NoNewLineBeforeClosingTag;
import com.jwebmp.core.base.html.interfaces.NoNewLineForRawText;
import com.jwebmp.core.base.html.interfaces.children.AudioChildren;
import com.jwebmp.core.base.html.interfaces.events.GlobalEvents;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;

/**
 * Renders an HTML {@code audio} element. Embeds sound. Configure a {@code src} URL or source children, and
 * enable browser controls with {@code controls}.
 *
 * @see <a href="https://html.spec.whatwg.org/multipage/media.html#the-audio-element">HTML Living Standard</a>
 * @param <J> the concrete component type used by fluent methods
 * @author MMagon
 * @version 1.0
 * @since 2014/10/26
 */
public class Audio<J extends Audio<J>>
        extends Component<AudioChildren, AudioAttributes, GlobalFeatures, GlobalEvents, J>
        implements NoNewLineBeforeClosingTag, NoNewLineForRawText {
    /**
     * Constructs a new instance of audio
     */
    public Audio() {
        this(null);
    }

    /**
     * The audio source of the file
     * <p>
     *
     * @param src
     */
    public Audio(String src) {
        super(ComponentTypes.Audio);
        addAttribute(AudioAttributes.Src, src);
    }
}
