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

import com.jwebmp.core.base.html.DescriptionList;
import com.jwebmp.core.base.html.DescriptionTag;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class DescriptionTagTest {

    public DescriptionTagTest() {}

    @Test
    public void testDescriptionTag() {
        DescriptionTag dt = new DescriptionTag();
        DescriptionList dl = new DescriptionList();
        dl.add(dt);
        dt.setText("asdf");
        System.out.println(dl.toString(true));
        Assertions.assertEquals("<dl>\n" + "	<dt>asdf</dt>\n" + "</dl>", dl.toString(true));
    }

    @Test
    public void testDescriptionTagTiny() {
        DescriptionTag dt = new DescriptionTag();
        DescriptionList dl = new DescriptionList();
        dl.setTiny(true);
        dl.add(dt);
        dt.setText("asdf");
        System.out.println(dl.toString(true));
        Assertions.assertEquals("<dl><dt>asdf</dt></dl>", dl.toString(true));
    }
}
