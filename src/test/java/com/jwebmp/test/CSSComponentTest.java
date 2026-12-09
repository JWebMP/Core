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
package com.jwebmp.test;

import com.jwebmp.core.CSSComponent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class CSSComponentTest extends BaseTestClass {
    @Test
    public void getJQueryID() {}

    @Test
    public void getID() {
        CSSComponentImpl impl = new CSSComponentImpl();
        System.out.println(impl.getID(true));
        Assertions.assertEquals(".TestClass", impl.getID(true));
    }

    @Test
    public void renderHTML() {
        CSSComponentImpl impl = new CSSComponentImpl();
        impl.add("stuffs");
        System.out.println(impl.toString(true));
        Assertions.assertEquals(impl.toString(true), "");
    }

    private class CSSComponentImpl extends CSSComponent<CSSComponentImpl> {

        /**
         * Constructs a new CSS Class with the given features and events associated
         * <p>
         */
        public CSSComponentImpl() {
            super("TestClass");
        }
    }
}
