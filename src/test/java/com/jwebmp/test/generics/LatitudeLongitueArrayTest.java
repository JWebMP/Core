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
package com.jwebmp.test.generics;

import com.jwebmp.core.generics.LatitudeLongitueArray;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class LatitudeLongitueArrayTest {

    public LatitudeLongitueArrayTest() {}

    @Test
    public void testEmpty() {
        LatitudeLongitueArray lat = new LatitudeLongitueArray();

        System.out.println(lat);
    }

    @Test
    public void testCoords() {
        LatitudeLongitueArray lat = new LatitudeLongitueArray();
        lat.setX(5.0);
        lat.setY(6.0);
        System.out.println(lat);
    }
}
