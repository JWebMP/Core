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

import com.jwebmp.core.base.html.BiDirectionalOverride;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author MMagon
 */
public class BiDirectionalOverrideTest {

    public BiDirectionalOverrideTest() {}

    /**
     * Test of setText method, of class BiDirectionalIsolation.
     */
    @Test
    public void testSetText() {
        BiDirectionalOverride bdo = new BiDirectionalOverride();
        bdo.setText("set text demo");
        System.out.println(bdo.toString(true));
        Assertions.assertEquals("<bdo>set text demo</bdo>", bdo.toString(true));
    }
}
