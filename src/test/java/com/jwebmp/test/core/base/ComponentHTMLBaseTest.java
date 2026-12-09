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
package com.jwebmp.test.core.base;

import com.jwebmp.core.Event;
import com.jwebmp.core.base.ComponentBase;
import com.jwebmp.core.base.ComponentEventBase;
import com.jwebmp.core.base.ComponentHTMLAttributeBase;
import com.jwebmp.core.base.ComponentHTMLBase;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.events.click.ClickAdapter;
import io.smallrye.mutiny.Uni;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author ged_m
 */
public class ComponentHTMLBaseTest {

    public ComponentHTMLBaseTest() {}

    @Test
    public void testInlineClosingTag() {
        ComponentHTMLBase tag = new ComponentHTMLAttributeBase(ComponentTypes.Area);
        // tag.setInlineClosingTag(true);
        tag.setID("testTag");
        // System.out.println(tag.toString());
        System.out.println(tag.toString(4));
        Assertions.assertEquals("				<area id=\"testTag\">\n" + "				</area>", tag.toString(4));
    }

    @Test
    public void testInlineClosingTagTiny() {
        ComponentHTMLBase tag = new ComponentHTMLAttributeBase(ComponentTypes.Area);
        // tag.setInlineClosingTag(true);
        tag.setTiny(true);
        tag.setID("testTag");
        System.out.println(tag.toString(4));
        Assertions.assertEquals("<area id=\"testTag\"></area>", tag.toString(4));
    }

    @Test
    public void testTabIndentRawText() {
        ComponentHTMLBase tag = new ComponentHTMLAttributeBase(ComponentTypes.Area);
        tag.setText("Raw Text");
        tag.setID("testTag");
        System.out.println(tag.toString(4));
        Assertions.assertEquals("				<area id=\"testTag\">Raw Text\n" + "				</area>", tag.toString(4));
    }

    @Test
    public void testTabIndent() {
        ComponentHTMLBase tag = new ComponentHTMLAttributeBase(ComponentTypes.Area);
        tag.setID("testTag");
        System.out.println(tag.toString(4));
        Assertions.assertEquals("				<area id=\"testTag\">\n" + "				</area>", tag.toString(4));
    }

    @Test
    public void testTabIndentTiny() {
        ComponentHTMLBase tag = new ComponentHTMLAttributeBase(ComponentTypes.Area);
        tag.setID("testTag");
        tag.setTiny(true);
        System.out.println(tag.toString(4));
        Assertions.assertEquals("<area id=\"testTag\"></area>", tag.toString(4));
    }

    @Test
    public void testTagRendering() {
        ComponentHTMLBase tag = new ComponentHTMLAttributeBase(ComponentTypes.Area);
        tag.setID("testTag");
        tag.setTiny(true);
        Assertions.assertEquals("<area id=\"testTag\"></area>", tag.toString(true));
        Assertions.assertTrue(tag.toJson().contains("\"componentClass\""));
    }

    @Test
    public void testClone() {
        Div shell = new Div();

        shell.setID("shell");
        // shell.addJavaScriptReference(JQueryReferencePool.JQueryV2.getJavaScriptReference());
        shell.addEvent(new ClickAdapter(new Div()) {
            @Override
            public Uni<Void> onClick(AjaxCall call, AjaxResponse response) {
                throw new UnsupportedOperationException(
                        "Not supported yet."); // To change body of generated methods, choose Tools | Templates.
            }
        });
        Event.class.cast(shell.getEvents().stream().findFirst().get()).setID("clickEvent");
        String eventJson = shell.toJson();
        Assertions.assertTrue(eventJson.contains("\"events\""));
        Assertions.assertTrue(eventJson.contains("\"clickEvent\""));

        ComponentBase shell2 = shell.cloneComponent();
        shell2.setID("shell2");
        Assertions.assertInstanceOf(Div.class, shell2);
        Assertions.assertEquals(1, ((Div) shell2).getEvents().size());
        System.out.println(shell);
        System.out.println(shell2);
        String shellExpected = "{\n" + "  \"id\" : \"shell\",\n"
                + "  \"componentType\" : \"abbreviation\",\n"
                + "  \"tiny\" : false,\n"
                + "  \"configured\" : true,\n"
                + "  \"initialized\" : true,\n"
                + "  \"touched\" : false,\n"
                + "  \"sortOrder\" : 1000,\n"
                + "  \"renderAfterLoad\" : false,\n"
                + "  \"javascriptRenderedElsewhere\" : false,\n"
                + "  \"events\" : [ {\n"
                + "    \"id\" : \"clickEvent\",\n"
                + "    \"componentType\" : \"event\",\n"
                + "    \"tiny\" : false,\n"
                + "    \"configured\" : true,\n"
                + "    \"initialized\" : true,\n"
                + "    \"touched\" : false,\n"
                + "    \"sortOrder\" : 1000,\n"
                + "    \"name\" : \"click\",\n"
                + "    \"renderAfterLoad\" : false,\n"
                + "    \"javascriptRenderedElsewhere\" : false,\n"
                + "    \"registeredComponents\" : [ \"com.jwebmp.core.base.html.Div\" ],\n"
                + "    \"eventType\" : \"click\"\n"
                + "  } ],\n"
                + "  \"componentClass\" : \"com.jwebmp.core.base.ComponentEventBase\"\n"
                + "}";
        String shell2Expected = "{\n" + "  \"id\" : \"shell2\",\n"
                + "  \"componentType\" : \"abbreviation\",\n"
                + "  \"tiny\" : false,\n"
                + "  \"configured\" : true,\n"
                + "  \"initialized\" : true,\n"
                + "  \"touched\" : false,\n"
                + "  \"sortOrder\" : 1000,\n"
                + "  \"renderAfterLoad\" : false,\n"
                + "  \"javascriptRenderedElsewhere\" : false,\n"
                + "  \"events\" : [ {\n"
                + "    \"id\" : \"clickEvent\",\n"
                + "    \"componentType\" : \"event\",\n"
                + "    \"tiny\" : false,\n"
                + "    \"configured\" : true,\n"
                + "    \"initialized\" : true,\n"
                + "    \"touched\" : false,\n"
                + "    \"sortOrder\" : 1000,\n"
                + "    \"name\" : \"click\",\n"
                + "    \"renderAfterLoad\" : false,\n"
                + "    \"javascriptRenderedElsewhere\" : false,\n"
                + "    \"registeredComponents\" : [ \"com.jwebmp.core.base.html.Div\" ],\n"
                + "    \"eventType\" : \"click\"\n"
                + "  } ],\n"
                + "  \"componentClass\" : \"com.jwebmp.core.base.ComponentEventBase\"\n"
                + "}";
        //		Assertions.assertEquals(shell.toString(), shellExpected);
        //		Assertions.assertEquals(shell2.toString(), shell2Expected);
    }
}
