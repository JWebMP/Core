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
package com.jwebmp.test.base.html;

import com.jwebmp.core.base.html.PreFormattedText;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class PreFormattedTextTest {

    public PreFormattedTextTest() {}

    /**
     * Test of setText method, of class PreFormattedText.
     */
    @Test
    public void testSetText() {
        System.out.println("setText");
        String preFormattedText = "";
        PreFormattedText instance = new PreFormattedText("pre");
        instance.setID("id");
        System.out.println(instance.toString(true));
        assertEquals("" + "<pre id=\"id\">pre</pre>", instance.toString(true));
    }
}
