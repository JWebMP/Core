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

import com.jwebmp.core.base.html.Canvas;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.base.html.attributes.CanvasAttributes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class CanvasTest extends BaseTestClass {

    public CanvasTest() {}

    @Test
    public void testSomeMethod() {
        System.out.println("neg");
        Canvas<?> c21 = new Canvas<>();
        System.out.println("asdfg");
        c21.addAttribute(CanvasAttributes.Height, "asdf");
        System.out.println(c21.toString(true));
        Canvas<?> c = new Canvas<>();
        c.setID("Canvas");
        c.addAttribute(CanvasAttributes.Height, "200px");
        c.addAttribute(CanvasAttributes.Width, "200px");
        System.out.println(c.toString(true));
        Assertions.assertEquals("<canvas height=\"200px\" id=\"Canvas\" width=\"200px\"></canvas>", c.toString(true));
    }
}
