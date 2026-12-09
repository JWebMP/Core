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

import com.jwebmp.core.base.html.Head;
import com.jwebmp.core.base.html.Html;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.Page;
import com.jwebmp.core.base.servlets.enumarations.DevelopmentEnvironments;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class HeadTest extends BaseTestClass {

    Head instance = new Head();

    public HeadTest() {
        // System.out.println("Testing <HEAD> Tag");
    }

    /**
     * I expect the head tag to show, to see that it's being added The page object manages the presentation of it
     */
    @Test
    public void testOutput() {
        System.out.println("testOutput");

        System.out.println(instance.toString(true));
        String expResult = "<head></head>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testTiny() {
        String expResult;
        String result;
        instance.setTiny(true);
        expResult = "<head></head>";
        result = instance.toString(true);
        System.out.println(instance.toString(true));
        assertEquals(expResult, result);
    }

    @Test
    public void testHtml() {
        String result;
        String expResult;
        Html html = getInstance();
        html.setTiny(false);
        expResult =
                "<!DOCTYPE html>\n" + "<html>\n" + "\t<head></head>\n" + "\t<body id=\"body\"></body>\n" + "</html>";
        result = html.toString(true);
        System.out.println(html.toString(true));
        assertEquals(expResult, result);
    }

    @Test
    public void testHtmlTiny() {
        String result;
        String expResult;
        Page html = getInstance();
        html.setTiny(true);
        html.setRunningEnvironment(DevelopmentEnvironments.Production);
        expResult = "<!DOCTYPE html><html><head></head><body id=\"body\"></body></html>";
        result = html.toString(true);
        System.out.println(html.toString(true));
        assertEquals(expResult, result);
    }
}
