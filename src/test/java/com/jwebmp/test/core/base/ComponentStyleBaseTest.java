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
