/*
 * Copyright (C) 2015 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
