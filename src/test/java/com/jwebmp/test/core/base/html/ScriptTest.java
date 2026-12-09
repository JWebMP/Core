/*
 * Copyright (C) 2014 MMagon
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

import com.jwebmp.core.base.html.Script;
import com.jwebmp.core.base.html.attributes.ScriptAttributes;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class ScriptTest {

    public ScriptTest() {}

    @Test
    public void testJavascript() {
        java.util.Date start = new java.util.Date();
        Script s = new Script("src");
        // java.util.Date construct = new java.util.Date();
        // System.out.println("Script Construct Time [" + (construct.getTime() - start.getTime()) + "]");
        s.setJavascript("javascript");
        // java.util.Date attribute = new java.util.Date();
        // System.out.println("Script Attribute Time [" + (attribute.getTime() - start.getTime()) + "]");
        StringBuilder sb = new StringBuilder(s.toString(true));
        java.util.Date html = new java.util.Date();
        System.out.println("Script HTML Time [" + (html.getTime() - start.getTime()) + "]");
        System.out.println(sb.toString());

        start = new java.util.Date();
        s = new Script();
        s.setJavascript("javascript");
        html = new java.util.Date();
        sb = new StringBuilder(s.toString(true));
        System.out.println("Second Script Construct Time [" + (html.getTime() - start.getTime()) + "]");
        System.out.println(sb.toString());

        Script s1 = new Script();
        Script s2 = new Script();
        assertEquals(s1, s2);

        s2.addAttribute(ScriptAttributes.Type, "type");
        System.out.println(s1.equals(s2));
    }
}
