/*
 * Copyright (C) 2015 GedMarc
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

import com.jwebmp.core.base.html.TextArea;
import com.jwebmp.core.base.html.inputs.InputTextAreaType;
import com.jwebmp.test.BaseTestClass;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class TextAreaTest extends BaseTestClass {

    public TextAreaTest() {}

    @Test
    void inputTextAreaValueReadsAndRendersItsText() {
        InputTextAreaType<?> input = new InputTextAreaType<>();
        Assertions.assertEquals("", input.getValue());
        Assertions.assertSame(input, input.setValue("A note"));
        Assertions.assertEquals("A note", input.getValue());
        String html = input.toString(true);
        Assertions.assertTrue(html.contains("A note"), html);
        Assertions.assertFalse(html.contains(" type="), html);
        Assertions.assertSame(input, input.setValue(null));
        Assertions.assertEquals("", input.getValue());
    }

    @Test
    public void testSomeMethod() {
        TextArea ta = new TextArea("default text");
        ta.setID("id");
        System.out.println(ta.toString(true));
        Assertions.assertEquals("" + "<textarea id=\"id\">default text</textarea>", ta.toString(true));
    }
}
