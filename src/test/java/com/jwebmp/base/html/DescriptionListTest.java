/*
 * Copyright (C) 2014 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.test.base.html;

import com.jwebmp.core.base.html.DataDescription;
import com.jwebmp.core.base.html.DescriptionList;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class DescriptionListTest {

    public DescriptionListTest() {}

    @Test
    public void testDescriptionList() {
        DescriptionList dl = new DescriptionList();
        dl.add(new DataDescription("Data Description"));
        System.out.println(dl.toString(true));
    }
}
