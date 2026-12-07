/*
 * Copyright (C) 2015 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
