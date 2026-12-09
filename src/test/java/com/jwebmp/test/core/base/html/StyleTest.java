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

import com.jwebmp.core.base.html.Style;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author GedMarc
 */
public class StyleTest {

    public StyleTest() {}

    /**
     * Test of getCSS method, of class Style.
     */
    @Test
    public void testGetCSS() {
        String css = ".fixture { color: red; }";
        Style<?, ?> style = new Style<>();
        style.setCSS(css);

        assertEquals(css, style.getCSS());
        assertEquals("<style>" + css + "</style>", style.toString(true));
    }
}
