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

import com.jwebmp.core.base.html.CSSLink;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.core.utilities.EscapeChars;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class ComponentHTMLAttributeBaseTest {

    public ComponentHTMLAttributeBaseTest() {}

    @Test
    public void rendersBareAttributesAndOmitsNullAttributes() {
        var div = new Div<>();
        div.addAttribute("fixture-enabled", "");
        div.addAttribute("fixture-unset", null);

        String html = div.toString(true);
        assertTrue(html.contains(" fixture-enabled>"), html);
        assertFalse(html.contains("fixture-unset"), html);

        div.removeAttribute("fixture-enabled");
        assertFalse(div.toString(true).contains("fixture-enabled"));
    }

    @Test
    public void preservesEscapedTextAndAttributeValuesInRenderedHtml() {
        var paragraph = new Paragraph<>(EscapeChars.forHTML("Vanilla & <Cherry>"));
        paragraph.addAttribute("data-label", EscapeChars.forHTML("Say \"Hi\" & <Bye>"));

        String html = paragraph.toString(true);
        assertTrue(html.contains("data-label=\"Say &quot;Hi&quot; &amp; &lt;Bye&gt;\""), html);
        assertTrue(html.contains("Vanilla &amp; &lt;Cherry&gt;"), html);
        assertFalse(html.contains("<Cherry>"), html);
    }

    @Test
    public void testNullAttribute() {
        CSSLink link = (CSSLink) new CSSLink(null, "rel", "href").setID("id");
        System.out.println(link.toString(true));
        if (link.toString(true).contains("type=\"null\"")) {
            fail("Inserting null as attribute values");
        }
    }

    @Test
    public void rendersValidStyleDeclarationsAroundMalformedInput() {
        var div = new Div<>();
        assertSame(div, div.addStyle("color:red;background-black;background-image:url(https://example.test/image.png)"));

        assertEquals("red", div.getStyles().get("color"));
        assertEquals("url(https://example.test/image.png)", div.getStyles().get("background-image"));
        assertEquals(2, div.getStyles().size());
        String rendered = div.toString(true);
        assertTrue(rendered.contains("color:red;"), rendered);
        assertTrue(rendered.contains("background-image:url(https://example.test/image.png);"), rendered);
        assertFalse(rendered.contains("background-black"), rendered);
    }
}
