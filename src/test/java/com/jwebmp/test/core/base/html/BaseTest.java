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

import com.jwebmp.core.base.html.Base;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.client.Browsers;
import com.jwebmp.core.base.html.attributes.BaseAttributes;
import com.jwebmp.testing.IBaseTest;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author MMagon
 */
public class BaseTest extends BaseTestClass {

    @AfterAll
    public static void tearDownAll() {
        IBaseTest.tearDownAll();
    }

    @BeforeAll
    public static void initializeAll() {
        IBaseTest.initializeAll();
    }

    @Override
    @AfterEach
    public void tearDown() {
        super.tearDown();
    }

    @Override
    @BeforeEach
    public void initialize() {
        super.initialize();
    }

    public BaseTest() {}

    @Test
    public void testBaseOutputTiny() {
        Page<?> page = getInstance();
        Base instance = new Base();
        page.getOptions().setBase(instance);
        instance.addAttribute(BaseAttributes.Target, "Target Frame");
        instance.addAttribute(BaseAttributes.HRef, "This is a link to something");
        instance.setTiny(true);
        System.out.println(instance.toString(true));
        String expResult = "<base href=\"This is a link to something\" target=\"Target Frame\">";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testBaseOutputOldBrowsers() {
        Page<?> page = getInstance();
        Base instance = new Base();
        page.getOptions().setBase(instance);
        instance.addAttribute(BaseAttributes.Target, "Target Frame");
        instance.addAttribute(BaseAttributes.HRef, "This is a link to something");
        /**
         * Test XHTML change to the tag
         */
        page.setBrowser(Browsers.InternetExplorer6);
        String expResult = "<base href=\"This is a link to something\" target=\"Target Frame\"/>";
        String result = instance.toString(true);
        System.out.println(instance.toString(true));
        assertEquals(expResult, result);
    }

    @Test
    public void testBaseOutputOldBrowsersTiny() {
        Page<?> page = getInstance();
        Base instance = new Base();
        page.getOptions().setBase(instance);
        instance.addAttribute(BaseAttributes.Target, "Target Frame");
        instance.addAttribute(BaseAttributes.HRef, "This is a link to something");
        /**
         * Test XHTML change to the tag
         */
        page.setBrowser(Browsers.InternetExplorer6);
        String expResult = "<base href=\"This is a link to something\" target=\"Target Frame\"/>";
        String result = instance.toString(true);
        System.out.println(instance.toString(true));
        assertEquals(expResult, result);
    }

    @Test
    public void testBaseOutput() {
        Page<?> page = getInstance();
        Base instance = new Base();
        page.getOptions().setBase(instance);
        instance.addAttribute(BaseAttributes.Target, "Target Frame");
        instance.addAttribute(BaseAttributes.HRef, "This is a link to something");
        System.out.println(instance.toString(true));
        String expResult = "<base href=\"This is a link to something\" target=\"Target Frame\">";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testBaseTiny() {
        Page<?> page = getInstance();
        Base instance = new Base();
        page.getOptions().setBase(instance);
        instance.addAttribute(BaseAttributes.Target, "Target Frame");
        instance.addAttribute(BaseAttributes.HRef, "This is a link to something");
        System.out.println(instance.toString(true));
        String expResult;
        String result;
        page.setTiny(false);
        System.out.println(page.toString(true));
        expResult = "<!DOCTYPE html>\n" + "<html>\n"
                + "\t<head>\n"
                + "\t\t<base href=\"This is a link to something\" target=\"Target Frame\">\n"
                + "\t</head>\n"
                + "\t<body id=\"body\"></body>\n"
                + "</html>";
        result = page.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testBaseTinyPage() {
        Page<?> page = getInstance();
        Base instance = new Base();
        page.getOptions().setBase(instance);
        instance.addAttribute(BaseAttributes.Target, "Target Frame");
        instance.addAttribute(BaseAttributes.HRef, "This is a link to something");
        System.out.println(instance.toString(true));
        String expResult;
        String result;

        page.setTiny(true);
        System.out.println(page.toString(true));
        expResult =
                "<!DOCTYPE html><html><head><base href=\"This is a link to something\" target=\"Target Frame\"></head><body id=\"body\"></body></html>";
        result = page.toString(true);
        assertEquals(expResult, result);
    }
}
