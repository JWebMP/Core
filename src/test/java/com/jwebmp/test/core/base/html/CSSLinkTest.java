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

package com.jwebmp.test.core.base.html;

import com.jwebmp.core.base.html.CSSLink;
import com.jwebmp.core.base.html.Comment;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.client.Browsers;
import com.jwebmp.core.base.html.attributes.CSSLinkAttributes;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class CSSLinkTest extends BaseTestClass {

    CSSLink instance;

    public CSSLinkTest() {
        instance = new CSSLink("");
    }

    @Test
    public void testOutput() {
        Page<?> page = getInstance();
        page.getBody().add(new Comment("meh"));
        page.getHead().add(instance);
        instance.addAttribute(CSSLinkAttributes.Target, "Target Frame");
        instance.addAttribute(CSSLinkAttributes.HRef, "This is a link to something");
        System.out.println(instance.toString(true));
        String expResult =
                "<link href=\"This is a link to something\" rel=\"stylesheet\" target=\"Target Frame\" type=\"text/css\">";
        String result = instance.toString(true);
        assertEquals(expResult, result);

        instance.setTiny(true);
        System.out.println(instance.toString(true));
        assertEquals(expResult, result);
        instance.setPage(page);
        /**
         * Test XHTML change to the tag
         */
        instance.getPage().setBrowser(Browsers.InternetExplorer6);
        expResult =
                "<link href=\"This is a link to something\" rel=\"stylesheet\" target=\"Target Frame\" type=\"text/css\">";
        instance.setTiny(false);
        result = instance.toString(true);
        System.out.println(instance.toString(true));
        System.out.println(expResult);
        assertEquals(expResult, result);

        instance.setTiny(true);
        System.out.println(instance.toString(true));
        assertEquals(expResult, result);
    }
}
