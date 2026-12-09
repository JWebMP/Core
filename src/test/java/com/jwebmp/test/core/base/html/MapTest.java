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

import com.jwebmp.core.base.html.Map;
import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class MapTest {

    public MapTest() {}

    /**
     * Test of preConfigure method, of class Map.
     */
    @Test
    public void testPreConfigure() {
        System.out.println("preConfigure");
        Map instance = new Map();
        instance.setID("id");
        instance.addAttribute(GlobalAttributes.Name, "id");
        System.out.println(instance.toString(true));

        Assertions.assertEquals("<map id=\"id\" name=\"id\"></map>", instance.toString(true));
    }
}
