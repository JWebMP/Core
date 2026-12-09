/*
 * Copyright (C) 2016 ged_m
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
package com.jwebmp.test.core.base;

import com.jwebmp.test.BaseTestClass;
import com.jwebmp.core.base.ComponentBase;
import com.jwebmp.core.base.ComponentDependencyBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

/**
 * @author ged_m
 */
public class ComponentDependancyBaseTest extends BaseTestClass {

    public ComponentDependancyBaseTest() {}

    @Test
    public void testReferences() {
        com.jwebmp.core.base.ComponentDependencyBase cd =
                new com.jwebmp.core.base.ComponentDependencyBase(ComponentTypes.Abbreviation);
        cd.setID("ID");
        Assertions.assertThrows(NullPointerException.class, new Executable() {
            @Override
            public void execute() {
                cd.addCssReference(null);
            }
        });
        System.out.println(cd);
        /*		Assertions.assertEquals(
        "{\n" + "  \"id\" : \"ID\",\n" + "  \"componentType\" : \"abbreviation\",\n" + "  \"tiny\" : false,\n" + "  " + "\"configured\"" + " : true,\n" + "  \"initialized\" : true,\n" + "  \"touched\" : false,\n" + "  " + "\"javascriptReferences\" : [ {\n" + "    \"cordovaRequired\" : false,\n" + "    \"name\" : \"AjaxEnabler\",\n" + "    \"version\" : 1.0,\n" + "    " + "\"reference\" : \"javascript/jwebswing/ajax-enabler.js\"\n" + "  } ],\n" + "  \"componentClass\" : \"com.jwebmp.core.base.ComponentDependancyBase\"\n" + "}",
        cd.toJson());*/
    }

    @Test
    public void testClone() {
        com.jwebmp.core.base.ComponentDependencyBase shell = new ComponentDependencyBase(ComponentTypes.Abbreviation);
        shell.setID("shell");
        ComponentBase shell2 = shell.cloneComponent();
        shell2.setID("shell2");
        System.out.println(shell);
        System.out.println(shell2);
        String shellExpected = "{\n" + "  \" id\" : \"shell\",\n"
                + "  \"componentType\" : \"abbreviation\",\n"
                + "  \"tiny\" : false,\n"
                + "  \"configured\" : true,\n"
                + "  \"initialized\" : true,\n"
                + "  \"touched\" : false,\n" + "  " + "\"javascriptReferences\" : [ {\n"
                + "    \"cordovaRequired\" : false,\n" + "    \"name\" : "
                + "\"AjaxEnabler\",\n" + "    \"version\" : 1.0,\n" + "    \"reference\" : "
                + "\"javascript/jwebswing/ajax-enabler.js\"\n" + "  } ],\n"
                + "  \"componentClass\" : \"com.jwebmp.core.base.ComponentDependancyBase\"\n" + "}";
        String shell2Expected = "{\n" + "  \"id\" : \"shell2\",\n" + "  \"componentType\" : \"abbreviation\",\n"
                + "  \"tiny\" : false,\n" + "  \"configured\" : true,\n" + "  \"initialized\" : true,\n"
                + "  \"touched\" : false,\n" + "  " + "\"javascriptReferences\" : [ {\n"
                + "    \"cordovaRequired\" : false,\n" + "    \"name\" : "
                + "\"AjaxEnabler\",\n" + "    \"version\" : 1.0,\n" + "    \"reference\" : "
                + "\"javascript/jwebswing/ajax-enabler.js\"\n" + "  } ],\n"
                + "  \"componentClass\" : \"com.jwebmp.core.base.ComponentDependancyBase\"\n" + "}";
        // Assertions.assertEquals(shell.toJson(), shellExpected);
        // Assertions.assertEquals(shell2.toJson(), shell2Expected);
    }
}
