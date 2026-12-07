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
package com.jwebmp.test;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.Head;
import com.jwebmp.core.base.html.Meta;
import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.core.base.references.JavascriptReference;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author GedMarc
 */
public class ComponentTest extends BaseTestClass {

    public ComponentTest() {}

    @Test
    public void rendersHeadMetadataInInsertionOrder() {
        var head = new Head<>();
        var author = new Meta(Meta.MetadataFields.Author, "author fixture");
        var description = new Meta(Meta.MetadataFields.Description, "description fixture");
        head.add(author);
        head.add(description);

        assertEquals(List.of(author, description), head.getChildren());
        String html = head.toString(true);
        assertTrue(html.startsWith("<head>"), html);
        assertOrdered(html, "name=\"author\"", "name=\"description\"");
        assertTrue(html.contains("content=\"author fixture\""), html);
        assertTrue(html.contains("content=\"description fixture\""), html);
        assertTrue(html.endsWith("</head>"), html);
    }

    /**
     * Test of add method, of class Component.
     */
    @Test
    public void rendersTheSameHierarchyAfterRepeatedRendering() {
        var page = new Page<>();
        var panel = new DivSimple<>().setID("fixture-panel");
        var first = new Paragraph<>("First paragraph").setID("first");
        var second = new Paragraph<>("Second paragraph").setID("second");
        panel.addAttribute("data-role", "fixture");
        panel.add(first);
        panel.add(second);
        page.getBody().add(panel);

        assertEquals(List.of(first, second), panel.getChildren());
        String html = page.toString(true);
        assertOrdered(html, "id=\"fixture-panel\"", "id=\"first\"");
        assertOrdered(html, "id=\"first\"", "id=\"second\"");
        assertTrue(html.contains("data-role=\"fixture\""), html);
        assertEquals(html, page.toString(true));
        assertEquals(List.of(first, second), panel.getChildren());
    }

    @Test
    public void rendersScriptReferencesBySortOrderWithoutDuplicates() {
        var page = new Page<>();
        var early = new JavascriptReference("early", 1.0, "https://example.test/early.js", 10);
        var late = new JavascriptReference("late", 1.0, "https://example.test/late.js", 20);
        page.addJavaScriptReference(late).addJavaScriptReference(early).addJavaScriptReference(early);

        String html = page.toString(true);
        assertOrdered(html, "https://example.test/early.js", "https://example.test/late.js");
        assertEquals(html.indexOf("https://example.test/early.js"), html.lastIndexOf("https://example.test/early.js"));
    }

    private static void assertOrdered(String html, String first, String second) {
        int firstPosition = html.indexOf(first);
        int secondPosition = html.indexOf(second);
        assertTrue(firstPosition >= 0 && secondPosition > firstPosition, html);
    }
}
