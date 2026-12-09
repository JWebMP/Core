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

import com.jwebmp.core.base.html.ObjectTag;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Object
 * <p>
 * The Object object represents an HTML &lt;object&gt; element. Access an Object Object
 * <p>
 * You can access an &lt;object&gt; element by using getElementById(): var x = document.getElementById("myObject"); Try it Create an Object Object
 * <p>
 * You can create an &lt;object&gt; element by using the document.createElement() method:
 *
 * @author GedMarc
 * @version 1.0
 * @since 2014/12/29
 */
public class ObjectTagTest {

    public ObjectTagTest() {}

    @Test
    public void testSomeMethod() {
        ObjectTag ot = new ObjectTag();
        ot.setID("id");
        System.out.println(ot.toString(true));
        Assertions.assertEquals("" + "<object id=\"id\"></object>", ot.toString(true));
    }
}
