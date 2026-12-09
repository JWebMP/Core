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

import com.jwebmp.core.base.html.Html;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.client.Browsers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests all aspects of the HTML Raw Component
 *
 * @author MMagon
 */
public class HtmlTest extends BaseTestClass {

    public HtmlTest() {
        System.out.println("Testing <HTML> Tag");
    }

    /**
     * Test of getMinimumBrowserSupport method, of class HTML.
     */
    @Test
    public void testGetMinimumBrowserSupport() {
        // System.out.println("getMinimumBrowserSupport");
        Html instance = new HtmlImpl();
        instance.setBrowser(Browsers.Firefox19);
        Browsers expResult = Browsers.Firefox19;
        Browsers result = instance.getBrowser();
        assertEquals(expResult, result);
    }

    /**
     * Test of setMinimumBrowserSupport method, of class HTML.
     */
    @Test
    public void testSetMinimumBrowserSupport() {
        // System.out.println("setMinimumBrowserSupport");
        Browsers minimumBrowserSupport = null;
        Html instance = new HtmlImpl();
        instance.setBrowser(Browsers.Firefox19);
        Browsers expResult = Browsers.Firefox19;
        Browsers result = instance.getBrowser();
        assertEquals(expResult, result);
    }

    @Test
    public void testOutput() {
        // System.out.println("testOutput");
        Html instance = new HtmlImpl();
        instance.setBrowser(Browsers.Firefox19);
        System.out.println(instance.toString(true));
        String expResult =
                "<!DOCTYPE html>\n" + "<html>\n" + "\t<head></head>\n" + "\t<body id=\"body\"></body>\n" + "</html>";
        String result = instance.toString(true);
        assertEquals(expResult, result);

        instance.setTiny(true);
        expResult = "<!DOCTYPE html><html><head></head><body id=\"body\"></body></html>";
        result = instance.toString(true);
        System.out.println(instance.toString(true));
        assertEquals(expResult, result);
    }

    public class HtmlImpl extends Page<HtmlImpl> {

        public HtmlImpl() {
            super();
            setBrowser(Browsers.Chrome);
        }
    }
}
