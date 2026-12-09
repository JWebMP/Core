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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author GedMarc
 * @since 06 Feb 2017
 */
public class DateUtils {

    private static Date EndOfTime;

    static {
        try {
            EndOfTime = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss").parse("2999/12/31 11:59:59");
        } catch (ParseException ex) {
            Logger.getLogger(DateUtils.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Not Needed
     */
    private DateUtils() {
        // Nothing Needed
    }

    /**
     * Returns the shared end-of-time date. Its initial value is parsed from {@code 2999/12/31 11:59:59} in the
     *     default time zone.
     *
     * @return the live configured date, or {@code null} after being set to null
     */
    public static Date getEndOfTime() {
        return EndOfTime;
    }

    /**
     * Replaces the shared end-of-time date.
     *
     * @param endOfTime the date to retain by reference, which may be {@code null}
     */
    public static void setEndOfTime(Date endOfTime) {
        EndOfTime = endOfTime;
    }
}
