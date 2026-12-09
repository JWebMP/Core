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

import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.H1;
import com.jwebmp.core.htmlbuilder.css.borders.Border;
import com.jwebmp.core.htmlbuilder.css.borders.BorderCSS;
import com.jwebmp.core.htmlbuilder.css.borders.BorderLeftCSS;
import com.jwebmp.core.htmlbuilder.css.colours.ColourCSS;
import com.jwebmp.core.htmlbuilder.css.colours.ColourNames;
import com.jwebmp.core.htmlbuilder.css.composer.CSSComposer;
import com.jwebmp.core.htmlbuilder.css.enumarations.BorderStyles;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 * @since 17 Jan 2016
 */
@BorderCSS(
        BorderBottomColor = @ColourCSS("colourTop"),
        BorderLeftStyle = BorderStyles.Double,
        Border = @Border(Border = @BorderLeftCSS(BorderLeftColor = @ColourCSS("really deep colour"))))
public class BorderCSSObjectTest extends DivSimple<BorderCSSObjectTest> {

    @BorderCSS(BorderBottomColor$ = ColourNames.AntiqueWhite, Border = @Border())
    private H1 hello;

    public BorderCSSObjectTest() {
        hello = new H1("Testing CSS Object Hello Field");
        setID("TestBorder");
        hello.setID("text");
    }

    @Test
    public void testObject() {
        CSSComposer comp = new CSSComposer();
        comp.addComponent(this, true);
        System.out.println(comp.toString());
        // comp.getBlockMaster().reset();
        // comp.addComponent(hello, true);
        // hello.setBackgroundColor$(ColourNames.DarkGoldenRod);
        // System.out.println(comp);

        //        Assertions.assertEquals("#TestBorder {border:really deep
        // colour;border-bottom-color:colourTop;border-left-style:double;}#text {border-bottom-color:antiquewhite;}",
        // comp.toString());
    }
}
