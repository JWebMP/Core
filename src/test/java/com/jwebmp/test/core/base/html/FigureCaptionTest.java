/*
 * Copyright (C) 2014 GedMarc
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

import com.jwebmp.core.base.html.FigureCaption;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class FigureCaptionTest {

    public FigureCaptionTest() {}

    @Test
    public void testFigureCaption() {
        FigureCaption fc = new FigureCaption();
        fc.setID("id");
        fc.setText("This is FC");
        System.out.println(fc.toString(true));
        Assertions.assertEquals("<figcaption id=\"id\">This is FC</figcaption>", fc.toString(true));
    }
}
