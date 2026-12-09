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

import com.jwebmp.core.base.html.TableCell;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class TableCellTest {

    public TableCellTest() {}

    /**
     * Test of getColumnSpan method, of class TableCell.
     */
    @Test
    public void testGetColumnSpan() {
        TableCell tc = new TableCell("blah");
        tc.setID("id");
        tc.setID("id");
        System.out.println(tc.toString(true));
        Assertions.assertEquals("<td id=\"id\">blah</td>", tc.toString(true));

        tc.setColumnSpan(0);
        System.out.println(tc.toString(true));
        Assertions.assertEquals("<td colspan=\"0\" id=\"id\">blah</td>", tc.toString(true));
    }
}
