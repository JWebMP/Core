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

import com.jwebmp.core.base.html.Paragraph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class ParagraphTest {

    public ParagraphTest() {}

    /**
     * Test of getText method, of class Paragraph.
     */
    @Test
    public void testGetText() {
        System.out.println("getText");
        Paragraph instance = new Paragraph();
        instance.setID("Paragraph");
        System.out.println(instance.toString(true));
        String expResult = "<p id=\"Paragraph\"></p>";
        StringBuilder result = new StringBuilder(instance.toString(true));
        assertEquals(expResult, result.toString());
    }
}
