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
