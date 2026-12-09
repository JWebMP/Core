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
