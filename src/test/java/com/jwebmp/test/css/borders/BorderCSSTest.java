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
package com.jwebmp.test.css.borders;

import com.jwebmp.core.htmlbuilder.css.composer.CSSComposer;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashSet;

/**
 * @author GedMarc
 */
public class BorderCSSTest {

    public BorderCSSTest() {}

    @Test
    public void testBorder() {
        BorderCSSObjectTest cssObject = new BorderCSSObjectTest();
        CSSComposer composer = new CSSComposer();
        composer.addComponent(cssObject, new LinkedHashSet<>());
        System.out.println("out from : " + composer.toString());
        //   Assertions.assertEquals(composer.toString(), "#TestBorder {border:really deep
        // colour;border-bottom-color:colourTop;border-left-style:double;}#text {border-bottom-color:antiquewhite;}");
    }
}
