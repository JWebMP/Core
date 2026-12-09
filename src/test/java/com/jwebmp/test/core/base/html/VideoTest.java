/*
 * Copyright (C) 2015 GedMarc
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

import com.jwebmp.core.base.html.Video;
import com.jwebmp.core.base.html.attributes.VideoAttributes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class VideoTest {

    public VideoTest() {}

    @Test
    public void testSomeMethod() {
        Video v = new Video();
        v.setID("id");
        v.addAttribute(VideoAttributes.Src, "Source");
        System.out.println(v.toString(true));
        Assertions.assertEquals("" + "<video id=\"id\" src=\"Source\"></video>", v.toString(true));
    }
}
