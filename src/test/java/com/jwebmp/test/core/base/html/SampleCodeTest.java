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

import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.core.base.html.SampleCode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class SampleCodeTest {

    public SampleCodeTest() {}

    @Test
    public void testSomeMethod() {
        Paragraph p = new Paragraph("p");
        SampleCode sc = new SampleCode("sample code");
        p.setID("id");
        sc.setID("sc");
        p.add(sc);
        System.out.println(p.toString(true));
        Assertions.assertEquals("<p id=\"id\">p\n" + "	<samp id=\"sc\"></samp>\n" + "</p>", p.toString(true));
    }
}
