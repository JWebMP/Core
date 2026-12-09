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

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.Body;
import com.jwebmp.core.base.html.HeaderText;
import com.jwebmp.core.base.html.attributes.HeaderTypes;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class HeaderTest {

    public HeaderTest() {}

    /**
     * Test of equals method, of class HeaderText.
     */
    @Test
    public void testEquals() {
        Body b = new Body(new Page());
        b.add(new HeaderText(HeaderTypes.H3, "Text goes here"));
        b.add(new HeaderText(HeaderTypes.H6, "456"));

        System.out.println(b.toString(true));

        System.out.println("equals");
        Object obj = null;
        HeaderText instance = new HeaderText();
        boolean expResult = false;
        boolean result = instance.equals(obj);
        assertEquals(expResult, result);
    }
}
