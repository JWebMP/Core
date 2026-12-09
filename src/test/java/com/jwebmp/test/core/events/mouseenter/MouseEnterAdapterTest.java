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

package com.jwebmp.test.core.events.mouseenter;

import com.jwebmp.core.events.mouseenter.MouseEnterAdapter;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.DivSimple;
import io.smallrye.mutiny.Uni;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MouseEnterAdapterTest extends BaseTestClass {
    @Test
    public void test() {
        Div test = new DivSimple<>();
        test.setID("test");
        MouseEnterAdapter aa = new MouseEnterAdapter(test) {
            @Override
            public Uni<Void> onMouseEnter(AjaxCall call, AjaxResponse response) {
                return Uni.createFrom().voidItem();
            }
        };
        test.addEvent(aa.setID("test"));
        assertTrue(!test.getEvents().isEmpty());
    }

    @Test
    public void testDirective() {
        Div test = new DivSimple<>();
        test.setID("test");

        MouseEnterAdapter aa = new MouseEnterAdapter(test) {
            @Override
            public Uni<Void> onMouseEnter(AjaxCall call, AjaxResponse response) {
                return Uni.createFrom().voidItem();
            }
        };
        System.out.println(test.toString(0));
    }
}
