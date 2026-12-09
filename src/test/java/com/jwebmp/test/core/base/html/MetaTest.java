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

import com.jwebmp.core.base.client.HTMLVersions;
import com.jwebmp.core.base.html.Meta;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class MetaTest {

    public MetaTest() {}

    /**
     * Test of getMinimumSupportVersion method, of class Meta.
     */
    @Test
    public void testGetMinimumSupportVersion() {
        System.out.println("getMinimumSupportVersion");
        Meta instance = null;
        HTMLVersions expResult = null;
        instance = new Meta(Meta.MetadataFields.Author, "Author");
        System.out.println("This is tested in the page test");
        System.out.println(instance.toString(true));
    }
}
