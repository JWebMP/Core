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
import com.jwebmp.core.htmlbuilder.css.composer.CSSLineSorter;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class CSSLineSorterTest {

    public CSSLineSorterTest() {}

    @BeforeAll
    public static void setUpClass() {}

    @AfterAll
    public static void tearDownClass() {}

    @BeforeEach
    public void setUp() {}

    @AfterEach
    public void tearDown() {}

    /**
     * Test of compare method, of class CSSLineSorter.
     */
    @Test
    public void testCompare() {
        System.out.println("Testing Line Sorter Compare");
        CSSLine line1 = new CSSLine("Propert1", "Value1");
        CSSLine line2 = new CSSLine("text-decoration", "textDecoration");
        CSSLine line3 = new CSSLine("property2:value2");
        CSSLine line4 = new CSSLine("property2:value2");
        CSSLine line5 = new CSSLine("property2:value1");
        CSSLine line6 = new CSSLine("property1:value1");
        CSSLine line7 = new CSSLine("property1:value2");
        ArrayList<CSSLine> line = new ArrayList();
        line.add(line1);
        line.add(line2);
        line.add(line3);
        line.add(line4);
        line.add(line5);
        line.add(line6);
        line.add(line7);
        CSSLineSorter instance = new CSSLineSorter();
        Collections.sort(line, instance);

        if (line.indexOf(line1) != 0) {
            fail("Didn't sort correctly");
        } else if (line.indexOf(line2) != 6) {
            fail("Didn't sort correctly");
        } else if (line.indexOf(line5) != 3) {
            fail("didn't sort correctly");
        } else if (line.indexOf(line6) != 1) {
            fail("didn't sort correctly");
        }

        System.out.println("Line Sorting Compare Complete");
    }
}
