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

package com.jwebmp.test.core.utilities.dualquickpivot;

import com.jwebmp.core.utilities.dualquickpivot.QuickDualPivot;
import org.junit.jupiter.api.Test;

public class QuickDualPivotTest {
    @Test
    public void testMe() {
        String[] args = new String[] {"test", "asdf", "zxcvzxcv", "asdfasd"};
        QuickDualPivot.sort(args);
        for (int i = 0; i < args.length; i++) {
            System.out.println(args[i]);
        }
    }
}
