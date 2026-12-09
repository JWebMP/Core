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
package com.jwebmp.test.core.htmlbuilder.css.backgrounds;

import com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory;
import com.jwebmp.core.htmlbuilder.css.composer.CSSBlock;
import com.jwebmp.core.htmlbuilder.css.composer.CSSBlockIdentifier;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSTypes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Map;

/**
 * @author GedMarc
 */
public class BackgroundCSSTest {

    public BackgroundCSSTest() {}

    @Test
    public void testBackgroundOutput() {
        BackgroundCSSObjectTest cssObject = new BackgroundCSSObjectTest();
        CSSPropertiesFactory factory = new CSSPropertiesFactory();
        Map<String, Object> strings = factory.getCSS(cssObject);
        CSSBlock newBlock = factory.getCSSBlock("NewBlock", CSSTypes.None, strings, CSSBlockIdentifier.Class);
        System.out.println("out : " + newBlock.toString());
        Assertions.assertEquals(
                newBlock.toString(),
                ".NewBlock{background-attachment:inherit;background-color:colour1;background-image:url(url 1) url(url 2) ;}");
    }
}
