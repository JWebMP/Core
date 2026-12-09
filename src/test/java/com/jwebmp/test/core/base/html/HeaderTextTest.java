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

import com.jwebmp.core.base.html.*;
import com.jwebmp.core.base.html.attributes.HeaderTypes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class HeaderTextTest {
    public HeaderTextTest() {}

    @Test
    public void reset() {
        HeaderText h1 = new HeaderText(HeaderTypes.H1, "bla");
        HeaderText h2 = new HeaderText(HeaderTypes.H2, "bla");
        h1.setID("id");
        h2.setID("id2");
        System.out.println(h1.toString(true));
        System.out.println(h2.toString(true));
        Assertions.assertNotSame(h1, h2);
        h2.setHeaderType(HeaderTypes.H1);
        Assertions.assertFalse(h1.equals(h2));
        h2.setHeaderText("new text");
        Assertions.assertFalse(h1.equals(h2));
    }

    @Test
    public void allHeaders() {
        H1 h1 = new H1<>("bla").setID("id");
        H2 h2 = new H2<>("bla").setID("id");
        H3 h3 = new H3<>("bla").setID("id");
        H4 h4 = new H4<>("bla").setID("id");
        H5 h5 = new H5<>("bla").setID("id");
        H6 h6 = new H6<>("bla").setID("id");

        h1.setID("id");
        System.out.println(h1.toString(true));
        System.out.println(h2.toString(true));
        System.out.println(h3.toString(true));
        System.out.println(h4.toString(true));
        System.out.println(h5.toString(true));
        System.out.println(h6.toString(true));
    }
}
