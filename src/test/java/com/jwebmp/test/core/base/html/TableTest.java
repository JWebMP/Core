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

import com.jwebmp.core.base.html.Table;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class TableTest {

    public TableTest() {}

    /**
     * Test of getCellSpacing method, of class Table.
     */
    @Test
    public void testGetCellSpacing() {
        Table t = new Table();
        t.setCellSpacing(0);
        t.setID("id");
        System.out.println(t.toString(true));
        Assertions.assertEquals("<table cellspacing=\"0\" id=\"id\"></table>", t.toString(true));
    }

    @Test
    void readsAndRendersCellPaddingIndependentlyOfSpacing() {
        Table<?> table = new Table<>();
        Assertions.assertEquals(0, table.getCellPadding());
        Assertions.assertSame(table, table.setCellSpacing(3).setCellPadding(7));
        Assertions.assertEquals(3, table.getCellSpacing());
        Assertions.assertEquals(7, table.getCellPadding());
        String html = table.toString(true);
        Assertions.assertTrue(html.contains("cellspacing=\"3\""), html);
        Assertions.assertTrue(html.contains("cellpadding=\"7\""), html);
    }
}
