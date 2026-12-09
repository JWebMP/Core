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

import com.jwebmp.core.base.html.Audio;
import com.jwebmp.core.base.html.Source;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class SourceTest {

    public SourceTest() {}

    @Test
    public void testSomeMethod() {
        Audio a = new Audio("url");
        a.setID("id");
        Source s = new Source();
        s.setID("id");
        a.add(s);
        System.out.println(a.toString(true));
    }
}
