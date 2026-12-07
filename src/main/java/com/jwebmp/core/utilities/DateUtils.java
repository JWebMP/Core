/*
 * Copyright (C) 2017 GedMarc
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
