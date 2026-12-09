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
package com.jwebmp.test.core.base.html;

import com.jwebmp.core.base.html.Audio;
import com.jwebmp.core.base.html.attributes.AudioAttributes;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class AudioTest {

    public AudioTest() {}

    @Test
    public void testAudio() {
        Audio aud = new Audio("src");
        aud.setID("Audio");
        aud.addAttribute(AudioAttributes.Autoplay, true);
        System.out.println(aud.toString(true));
        assertEquals("<audio autoplay=\"true\" id=\"Audio\" src=\"src\"></audio>", aud.toString(true));
    }
}
