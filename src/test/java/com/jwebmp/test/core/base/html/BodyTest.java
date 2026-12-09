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

import com.jwebmp.core.base.html.Body;
import com.jwebmp.core.base.html.Comment;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.Page;
import com.jwebmp.core.generics.WebReference;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author MMagon
 */
public class BodyTest extends BaseTestClass {

    private Page<?> p;
    private Body b;

    public BodyTest() {
        resetBody();
    }

    private void resetBody() {
        p = new Page();
        b = p.getBody();
    }

    @Test
    public void testBody() {
        resetBody();
        System.out.println(b.toString(true));
        assertEquals("<body id=\"body\"></body>", b.toString(true));
    }
}
