/*
 * Copyright (C) 2017 GedMarc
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
package com.jwebmp.test.core.base;

import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.html.Body;
import com.jwebmp.core.base.html.Comment;
import com.jwebmp.core.base.html.Meta;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author ged_m
 */
public class ComponentStyleBaseTest extends BaseTestClass {

    public ComponentStyleBaseTest() {}

    @Test
    public void test() {
        com.jwebmp.core.base.ComponentHierarchyBase head =
                new com.jwebmp.core.base.ComponentHierarchyBase(ComponentTypes.Head);
        head.add(new Meta("name"));
        head.add(new Meta(Meta.MetadataFields.Author, "Author Me"));
        com.jwebmp.core.base.ComponentHierarchyBase body = new ComponentHierarchyBase(ComponentTypes.Body);
        System.out.println(head.toString());
        System.out.println(head.toString(true));
        System.out.println(body.toString(true));
    }

    @Test
    public void testCSS() {
        Page<?> p = getInstance();
        Body b = p.getBody();

        b.getCss().getBackground().setBackgroundColor$(ColourNames.DarkGoldenRod);
        b.add(new Comment("asdf"));
        // System.out.println(p.toString(true));
        p.getOptions().setDynamicRender(true);

        String html = p.toString(true);
        assertTrue(html.contains("<body id=\"body\""));
        assertTrue(b.renderCss(0).toString().contains("background-color:darkgoldenrod"));
        /*Assertions.assertEquals("<!DOCTYPE html>\n"
        + "<html>\n"
        + "	<head>\n"
        + "		<style type=\"text/css\">#body {background-color:darkgoldenrod;}</style>\n"
        + "	</head>\n"
        + "	<body id=\"body\">\n"
        + "		<!-- asdf -->\n"
        + "	</body>\n"
        + "</html>", p.toString(true));*/
    }

    @Test
    public void testAddStyle() {
        Page<?> p = new Page();
        p.addStyle("height", "100%");
        String output = p.toString(0);
        if (output.contains("nullheight")) {
            fail("Null rendered in style addition");
        }
        p.addStyle("height", "100%");
        output = p.toString(0);
        assertTrue(output.contains("height:100%"));
        System.out.println(p.toString(0));
    }
}
