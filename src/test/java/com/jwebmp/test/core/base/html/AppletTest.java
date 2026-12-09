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

import com.jwebmp.core.base.html.Applet;
import com.jwebmp.core.base.html.attributes.AppletAttributes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author ged_m
 */
public class AppletTest {

    public AppletTest() {}

    @Test
    public void testApplet() {
        Applet applet = new Applet();
        applet.setID("id");
        System.out.println(applet.toString(true));
        Assertions.assertEquals("<applet id=\"id\"></applet>", applet.toString(true));

        applet.addAttribute(AppletAttributes.Object, "applet object");
        applet.addAttribute(AppletAttributes.Align, "left");
        applet.addAttribute(AppletAttributes.CodeBase, "classFile");

        System.out.println(applet.toString(true));
        Assertions.assertEquals(
                "<applet align=\"left\" codebase=\"classFile\" id=\"id\" object=\"applet object\"></applet>",
                applet.toString(true));
    }
}
