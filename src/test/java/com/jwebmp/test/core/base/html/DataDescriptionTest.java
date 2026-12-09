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

import com.jwebmp.core.base.html.DataDescription;
import com.jwebmp.test.BaseTestClass;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author ged_m
 */
public class DataDescriptionTest extends BaseTestClass {

    public DataDescriptionTest() {}

    @Test
    public void testDataDescription() {
        DataDescription dd = new DataDescription("data desc");
        dd.setID("id");
        System.out.println(dd.toString(true));
        Assertions.assertEquals("<dd id=\"id\">data desc</dd>", dd.toString(true));
    }
}
