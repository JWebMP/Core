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

import lombok.extern.java.Log;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.StringTokenizer;
import java.util.logging.Level;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * Provides default text functions
 *
 * @author MMagon
 * @version 1.0
 * @since 08 May 2013
 */
@Log
public class TextUtilities {

    /**
     * No construction
     */
    private TextUtilities() {
        // Nothign needed
    }

    /**
     * Camel Case Replacement
     *
     * @param hello
     *
     * @return
     */
    public static synchronized StringBuilder cleanCamelCaseName(String hello) {
        return cleanCamelCaseName(new StringBuilder(hello));
    }

    /**
     * Camel Case Replacement
     *
     * @param buildStringSB
     *
     * @return
     */
    public static synchronized StringBuilder cleanCamelCaseName(StringBuilder buildStringSB) {
        String buildString = buildStringSB.toString();
        buildString = buildString.replace('$', CHAR_SPACE);
        buildString = buildString.replace(CHAR_UNDERSCORE, CHAR_DASH);
        buildString = buildString.replace(CHAR_DASH, CHAR_SPACE);
        String firstChar = buildString.substring(0, 1).toUpperCase();
        buildString = firstChar + buildString.substring(1, buildString.length());

        StringBuilder cleanCamelCase = new StringBuilder();
        char[] buildStringChars = buildString.toCharArray();
        char prevChar = '`';
        for (Character buildStringChar : buildStringChars) {
            if (prevChar == ' ' && !Character.isUpperCase(buildStringChar)) {
                buildStringChar = Character.toUpperCase(buildStringChar);
                cleanCamelCase.append(STRING_SPACE).append(buildStringChar);
            } else if (Character.isUpperCase(buildStringChar)) {
                cleanCamelCase.append(STRING_SPACE).append(buildStringChar);
            } else {
                cleanCamelCase.append(buildStringChar);
            }
        }

        return new StringBuilder(cleanCamelCase);
    }

    /**
     * Cleans the attribute name
     *
     * @param s
     *
     * @return
     */
    public static synchronized String cleanAttributeName(String s) {
        return TextUtilities.cleanAttributeName(new StringBuilder(s)).toString();
    }

    /**
     * Updates an attribute name by changing the enum to a clean format
     *
     * @param buildStringSB
     *
     * @return
     */
    public static synchronized StringBuilder cleanAttributeName(StringBuilder buildStringSB) {
        String buildString = buildStringSB.toString();
        buildString = buildString.replace('$', CHAR_SPACE);
        buildString = buildString.replace(CHAR_UNDERSCORE, CHAR_DASH);
        buildString = buildString.replace(CHAR_DASH, CHAR_SPACE).trim();
        StringTokenizer st = new StringTokenizer(buildString);
        StringBuilder outputString = new StringBuilder();
        while (st.hasMoreElements()) {
            StringBuilder newSb = new StringBuilder(st.nextToken());
            Character firstChar = newSb.charAt(0);
            firstChar = firstChar.toString().toUpperCase().charAt(0);
            String restOfIt = newSb.substring(1, newSb.length()).toLowerCase();
            newSb = new StringBuilder();
            newSb.append(firstChar);
            newSb.append(restOfIt);
            outputString.append(newSb).append(STRING_SPACE);
        }
        return new StringBuilder(outputString);
    }

    /**
     * Does the init cap
     *
     * @param s
     *
     * @return
     */
    public static synchronized String initCap(String s) {
        return TextUtilities.initCap(new StringBuilder(s)).toString();
    }

    /**
     * Performs an Init Cap
     *
     * @param s
     *
     * @return
     */
    public static synchronized StringBuilder initCap(StringBuilder s) {
        StringTokenizer st = new StringTokenizer(s.toString());
        StringBuilder buildString = new StringBuilder();
        while (st.hasMoreElements()) {
            StringBuilder newSb = new StringBuilder(st.nextToken());
            Character firstChar = newSb.charAt(0);
            firstChar = firstChar.toString().toUpperCase().charAt(0);
            newSb.deleteCharAt(0);
            newSb.insert(0, firstChar);
            buildString.append(newSb).append(STRING_SPACE);
        }
        return new StringBuilder(buildString);
    }

    /**
     * Returns a string of tabs the length of count
     *
     * @param tabCount
     * 		Number of tabs to append
     *
     * @return The output string of tabs
     */
    public static synchronized StringBuilder getTabString(Integer tabCount) {
        Integer indentationDepth = tabCount;
        StringBuilder tabIndents = new StringBuilder();
        for (int i = 0; i < indentationDepth; i++) {
            tabIndents.append("\t");
        }
        return tabIndents;
    }

    /**
     * Returns a stack trace as a string
     * <p>
     *
     * @param e
     * 		The Exception Object
     *
     * @return The Stack Trace as a String
     */
    public static synchronized String stackTraceToString(Throwable e) {
        String retValue = null;
        try (StringWriter sw = new StringWriter();
                PrintWriter pw = new PrintWriter(sw)) {
            e.printStackTrace(pw);
            retValue = sw.toString();
        } catch (IOException io) {
            log.log(Level.FINEST, "Stack trace produced IO Error", io);
        }
        return retValue;
    }

    /**
     * Looks up an enum constant by its exact, case-sensitive name.
     *
     * @param <T> the enum type
     * @param value the constant name
     * @param enumClass the class declaring the constant
     * @return the matching enum constant
     * @throws IllegalArgumentException if the name does not identify a constant of the supplied enum
     * @throws NullPointerException if either argument is null
     */
    public static <T extends Enum<T>> T getInstance(String value, Class<T> enumClass) {
        return Enum.valueOf(enumClass, value);
    }

    /**
     * Removes the last index of a group
     *
     * @param sb
     *
     * @return
     */
    public static StringBuilder removeLastInstanceOf(StringBuilder sb) {
        if (sb.length() > 0 && sb.lastIndexOf(STRING_COMMNA) != -1) {
            return sb.deleteCharAt(sb.lastIndexOf(STRING_COMMNA));
        }
        return sb;
    }
}
