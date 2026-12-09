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
package com.jwebmp.test.core.htmlbuilder.css;

import com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory;
import com.jwebmp.core.htmlbuilder.css.backgrounds.BackgroundCSSImpl;
import com.jwebmp.test.core.htmlbuilder.css.backgrounds.BackgroundCSSObjectTest;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.composer.CSSBlock;
import com.jwebmp.core.htmlbuilder.css.composer.CSSBlockIdentifier;
import com.jwebmp.core.htmlbuilder.css.enumarations.CSSTypes;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author GedMarc
 */
public class CSSPropertiesFactoryTest {

    private BackgroundCSSObjectTest cssObject = new BackgroundCSSObjectTest();
    private com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory factory;

    public CSSPropertiesFactoryTest() {}

    /**
     * Test of getCSSProperties method, of class CSSPropertiesFactory.
     */
    @Test
    public void testGetCSSPropertiesClass() {
        com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory factory =
                new com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory();
        Map<StringBuilder, Object> strings = factory.getCSS(cssObject);
        for (Map.Entry<StringBuilder, Object> entry : strings.entrySet()) {
            StringBuilder key = entry.getKey();
            Object value = entry.getValue();
            System.out.println("key - " + key + " [] " + value);
        }
        System.out.println("DONE WITH CLASS");
        try {
            Field[] f = cssObject.getClass().getDeclaredFields();
            for (Field field : f) {
                // System.out.println("field " + field.getName());
            }

            Field fHello = cssObject.getClass().getDeclaredField("hello");
            Map<StringBuilder, Object> strings2 = factory.getCSS(fHello, cssObject);
            for (Map.Entry<StringBuilder, Object> entry : strings2.entrySet()) {
                StringBuilder key = entry.getKey();
                Object value = entry.getValue();
                System.out.println("key - " + key + " [] " + value);
            }
        } catch (NoSuchFieldException ex) {
            Logger.getLogger(CSSPropertiesFactoryTest.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SecurityException ex) {
            Logger.getLogger(CSSPropertiesFactoryTest.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Test of getCSSPropertiesFields method, of class CSSPropertiesFactory.
     */
    @Test
    public void testCSSBlock() {
        com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory factory =
                new com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory();
        Map<String, Object> strings = factory.getCSS(cssObject);
        CSSBlock newBlock = factory.getCSSBlock("NewBlock", CSSTypes.None, strings, CSSBlockIdentifier.Id);
        System.out.println(newBlock);
    }

    /**
     * Test of getCSSPropertiesFields method, of class CSSPropertiesFactory.
     */
    @Test
    public void testCSSEnums() {
        com.jwebmp.core.htmlbuilder.css.CSSPropertiesFactory factory = new CSSPropertiesFactory();

        BackgroundCSSImpl back = new BackgroundCSSImpl();
        back.setBackgroundColor$(ColourNames.DarkGoldenRod);

        Map s = factory.getCSS(back);
        System.out.println(s);
    }

    /**
     * Test of toString method, of class CSSPropertiesFactory.
     */
    @Test
    public void testToString() {}
}
