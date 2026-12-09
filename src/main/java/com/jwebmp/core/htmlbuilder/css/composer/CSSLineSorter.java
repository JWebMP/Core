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

package com.jwebmp.core.htmlbuilder.css.composer;

import java.util.Comparator;

/**
 * Compares CSS Lines as a comparator
 *
 * @author MMagon
 * @version 1.0
 * @since 07 Apr 2013
 */
public class CSSLineSorter implements Comparator<CSSLine> {

    /**
     * Orders the CSS Lines by property then Value
     *
     * @param o1
     * 		Line 1
     * @param o2
     * 		Line 2
     *
     * @return -1 to 1
     */
    @Override
    public int compare(CSSLine o1, CSSLine o2) {
        if (o1.getProperty().compareTo(o2.getProperty()) == 0) {
            return o1.getValue().compareTo(o2.getValue());
        }
        return o1.getProperty().compareTo(o2.getProperty());
    }
}
