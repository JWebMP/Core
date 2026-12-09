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
package com.jwebmp.test.core.events.click;

import com.jwebmp.core.events.click.ClickAdapter;
import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.DivSimple;
import io.smallrye.mutiny.Uni;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class ClickAdapterTest extends BaseTestClass {

    public ClickAdapterTest() {}

    @Test
    public void test() {
        Div test = new DivSimple<>();
        test.setID("test");
        ClickAdapter aa = new ClickAdapter(test) {
            @Override
            public Uni<Void> onClick(AjaxCall call, AjaxResponse response) {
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

        ClickAdapter aa = new ClickAdapter(test) {
            @Override
            public Uni<Void> onClick(AjaxCall call, AjaxResponse response) {
                return Uni.createFrom().voidItem();
            }
        };
        test.addEvent(aa.setID("test"));
        System.out.println(test.toString(0));
    }

    @Test
    public void testDouble() {
        Div test = new DivSimple<>();
        test.setID("test");

        ClickAdapter aa = new ClickAdapter(test) {
            @Override
            public Uni<Void> onClick(AjaxCall call, AjaxResponse response) {
                return Uni.createFrom().voidItem();
            }
        };
        ClickAdapter ab = new ClickAdapter(test) {
            @Override
            public Uni<Void> onClick(AjaxCall call, AjaxResponse response) {
                return Uni.createFrom().voidItem();
            }
        };
        ab.setID("test4");
        test.addEvent(aa.setID("test"));
        test.addEvent(ab);
        System.out.println(test.toString(0));
    }
}
