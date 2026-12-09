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

import com.jwebmp.core.base.html.TableHeader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class TableHeaderTest {

    public TableHeaderTest() {}

    /**
     * Test of addTheming method, of class TableHeader.
     */
    @Test
    public void testAddTheming() {
        TableHeader th = new TableHeader("text");
        th.setID("id");
        System.out.println(th.toString(true));
        Assertions.assertEquals("" + "<th id=\"id\">text</th>", th.toString(true));
    }
}
