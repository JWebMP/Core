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

import com.jwebmp.core.base.html.BiDirectionalIsolation;
import com.jwebmp.core.base.html.Body;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.Page;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class BiDirectionalIsolationTest extends BaseTestClass {

    private BiDirectionalIsolation bdi = new BiDirectionalIsolation();
    private Page<?> p = new Page();
    private Body b = new Body(p);

    public BiDirectionalIsolationTest() {}

    /**
     * Test of setText method, of class BiDirectionalIsolation.
     */
    @Test
    public void testSetText() {
        getInstance();
        bdi.setText("set text demo");
        System.out.println(bdi.toString(true));
        Assertions.assertEquals("<bdi>set text demo</bdi>", bdi.toString(true));
    }
}
