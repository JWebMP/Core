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

import java.util.Random;
import java.util.UUID;

/**
 * @author Woops lost the site
 */
public class GUIDGenerator {
    /**
     * Never constructable
     */
    private GUIDGenerator() {
        // Static class
    }

    /**
     * Retrieve a new unique GUID
     *
     * @return
     */
    public static synchronized String generateGuid() {
        return "jw" + UUID.randomUUID().toString().substring(0, 6);
    }

    /**
     * Retrieve a new unique GUID
     *
     * @return
     */
    public static synchronized String generateGuidFull() {
        return UUID.randomUUID().toString();
    }

    /**
     * Pads a string to the given length with blanks
     *
     * @param original
     * @param length
     *
     * @return
     */
    public static String ensureLength(String original, int length) {
        StringBuilder output = new StringBuilder(original);
        int diff = output.length() - length;
        if (diff > 0) {
            // String is too long; trim it down to the proper side
            output.delete(0, length);
        } else if (diff < 0) {
            // String is too short; pad it with trailing zeroes
            for (int i = 0; i < diff; i++) {
                output.append("0");
            }
        }
        return output.toString();
    }

    /**
     * Returns a specific GUID section
     *
     * @param characters
     *
     * @return
     */
    public static String createGuidSection(int characters) {
        StringBuilder ret = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < characters; i++) {
            ret.append(Integer.toHexString(random.nextInt(15)));
        }
        return ret.toString();
    }
}
