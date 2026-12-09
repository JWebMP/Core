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

package com.jwebmp.test.core.htmlbuilder.css.composer;

import com.jwebmp.core.htmlbuilder.css.composer.CSSLine;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class CSSLineTest {

    public CSSLineTest() {}

    @BeforeAll
    public static void setUpClass() {}

    @AfterAll
    public static void tearDownClass() {}

    @BeforeEach
    public void setUp() {}

    @AfterEach
    public void tearDown() {}

    @Test
    public void testToString() {
        System.out.println("Testing CSS Line");
        CSSLine line1 = new CSSLine("Propert1", "Value1");
        assertEquals("propert1:Value1", line1.toString());
        CSSLine line2 = new CSSLine("text-decoration", "textDecoration");
        assertEquals("text-decoration:textDecoration", line2.toString());
        System.out.println("Passed CSS Line");
    }
}
