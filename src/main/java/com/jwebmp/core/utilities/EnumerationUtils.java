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
package com.jwebmp.core.utilities;

import java.util.Comparator;

/**
 * Utilities for Enumerations
 *
 * @author GedMarc
 * @since 28 Apr 2016
 */
public class EnumerationUtils {
    public static final EnumerationNameSorter enumNameSorter = new EnumerationNameSorter();

    /**
     * Instance only construction
     */
    private EnumerationUtils() {
        // No construction
    }

    /**
     * @return the shared comparator used to order enum constants by name
     */
    public static EnumerationNameSorter getEnumNameSorter() {
        return enumNameSorter;
    }

    /**
     * A sorter for an enumeration name by name
     */
    public static class EnumerationNameSorter implements Comparator<Enum> {
        @Override
        public int compare(Enum o1, Enum o2) {
            return o1.name().compareTo(o2.name());
        }
    }
}
