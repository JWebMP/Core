/*
 * Copyright (C) 2014 GedMarc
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

import com.jwebmp.core.base.html.BlockQuote;
import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.core.base.html.attributes.BlockQuoteAttributes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class BlockQuoteTest {

    BlockQuote bq = new BlockQuote();
    Paragraph p = new Paragraph("test");

    public BlockQuoteTest() {}

    @Test
    public void testBlockQuotes() {
        reset();
        System.out.println(bq.toString(true));
        Assertions.assertEquals(
                "<blockquote cite=\"cite\" id=\"id\">\n" + "\t<p id=\"id\">test</p>\n" + "</blockquote>",
                bq.toString(true));
    }

    private void reset() {
        bq = new BlockQuote();
        bq.addAttribute(BlockQuoteAttributes.Cite, "cite");
        bq.setID("id");
        p.setID("id");
        bq.add(p);
    }

    @Test
    public void testBlockQuotesTiny() {
        reset();
        bq.setTiny(true);
        System.out.println(bq.toString(true));
        Assertions.assertEquals(
                "<blockquote cite=\"cite\" id=\"id\"><p id=\"id\">test</p></blockquote>", bq.toString(true));
    }
}
