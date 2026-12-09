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

import com.jwebmp.core.base.html.Option;
import com.jwebmp.core.base.html.OptionGroup;
import com.jwebmp.core.base.html.Select;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class SelectTest {

    public SelectTest() {}

    @Test
    void removesMultipleAttributeAfterDisablingIt() {
        Select<?> select = new Select<>();
        Assertions.assertFalse(select.isMultiple());
        Assertions.assertFalse(select.toString(true).contains(" multiple"));

        Assertions.assertSame(select, select.setMultiple(true));
        Assertions.assertTrue(select.isMultiple());
        Assertions.assertTrue(select.toString(true).contains(" multiple"));

        Assertions.assertSame(select, select.setMultiple(false));
        Assertions.assertFalse(select.isMultiple());
        Assertions.assertFalse(select.toString(true).contains(" multiple"));
    }

    @Test
    public void testOptionGroups() {
        Select s = new Select();
        Option o = new Option("Option");
        OptionGroup op = new OptionGroup("Option Group");
        s.setID("id");
        o.setID("id");
        op.setID("id");
        s.add(op);
        op.add(o);

        System.out.println(s.toString(true));

        Assertions.assertEquals(
                "<select id=\"id\" name=\"id\">\n" + "\t<optgroup label=\"Option Group\">\n"
                        + "\t\t<option id=\"id\" label=\"Option\" value=\"Option\">Option</option>\n"
                        + "\t</optgroup>\n"
                        + "</select>",
                s.toString(true));
    }
}
