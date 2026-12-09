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

import com.jwebmp.core.base.html.Input;
import com.jwebmp.core.base.html.attributes.InputTextAttributes;
import com.jwebmp.core.base.html.attributes.InputTypes;
import com.jwebmp.core.base.html.inputs.InputCheckBoxType;
import com.jwebmp.core.base.html.inputs.InputTextType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author GedMarc
 */
public class InputTextTypeTest {

    public InputTextTypeTest() {}

    @Test
    void constructorAndSetterRenderTheSameDatetimeLocalToken() {
        Input<?, ?> constructed = new Input<>(InputTypes.Datetime_local);
        Input<?, ?> configured = new Input<>();
        assertSame(configured, configured.setInputType(InputTypes.Datetime_local));
        assertEquals(constructed.getInputType(), configured.getInputType());
        assertTrue(constructed.toString(true).contains("type=\"datetime-local\""));
        assertTrue(configured.toString(true).contains("type=\"datetime-local\""));
    }

    @Test
    public void testSomeMethod() {
        InputTextType itt = new InputTextType();
        itt.addAttribute(InputTextAttributes.Form, "form");
        System.out.println(itt.toString(true));
    }

    @Test
    public void testCheckBox() {
        InputCheckBoxType<?> itt = new InputCheckBoxType();
        itt.setText("text");
        System.out.println(itt.toString(true));

        Input<?, ?> itt2 = new Input<>();
        itt2.setText("text");
        System.out.println(itt2.toString(true));
    }
}
