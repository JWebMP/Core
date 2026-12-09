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

import com.jwebmp.core.base.html.SmallText;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class SmallTextTest {

    public SmallTextTest() {}

    @Test
    public void testSomeMethod() {
        SmallText st = new SmallText("Small Text");
        System.out.println(st.toString(true));
    }
}
