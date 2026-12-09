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

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jwebmp.test.core.base.html;

import com.jwebmp.core.base.html.Link;
import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class LinkTest {

    public LinkTest() {}

    /**
     * Test of getCSSClassName method, of class Link.
     */
    @Test
    public void testALink() {
        Link instance = getInstance();
        instance.setID("id");
        System.out.println(instance.toString(true));
        String expResult = "<a href=\"tt\" id=\"id\"></a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    private Link getInstance() {
        Link instance = new Link("tt");
        instance.setID("id");
        return instance;
    }

    /**
     * Test of getCSSClassName method, of class Link.
     */
    @Test
    public void testALinkWithAddress() {
        Link instance = new Link("Address");
        instance.setID("instance");
        instance.addAttribute(GlobalAttributes.ID, "instance");
        System.out.println(instance.toString(true));
        String expResult = "<a href=\"Address\" id=\"instance\"></a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testALinkWithAddressAndTarget() {
        Link instance = new Link("Address", "Target");
        instance.setID("instance");
        instance.addAttribute(GlobalAttributes.ID, "instance");
        System.out.println(instance.toString(true));
        String expResult = "<a href=\"Address\" id=\"instance\" target=\"Target\"></a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testALinkWithAddressAndTargetAndChildren() {
        Link instance = new Link("Address", "Target");
        instance.setID("id");
        Paragraph p = new Paragraph("Child");
        p.addAttribute(GlobalAttributes.ID, "instance");
        p.setID("od");
        instance.add(p);
        instance.addAttribute(GlobalAttributes.ID, "instance");
        System.out.println(instance.toString(true));
        String expResult =
                "" + "<a href=\"Address\" id=\"id\" target=\"Target\">\n" + "	<p id=\"od\">Child</p>\n" + "</a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    /**
     * Test of getCSSClassName method, of class Link.
     */
    @Test
    public void testALinkTiny() {
        Link instance = new Link("");
        instance.setID("instance");
        instance.setTiny(true);
        instance.setDirectToAddress(StaticStrings.STRING_HASH);
        instance.addAttribute(GlobalAttributes.ID, "instance");
        System.out.println(instance.toString(true));
        String expResult = "<a href=\"#\" id=\"instance\"></a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    /**
     * Test of getCSSClassName method, of class Link.
     */
    @Test
    public void testALinkWithAddressTiny() {
        Link instance = new Link("Address");
        instance.setID("instance");
        instance.setTiny(true);
        instance.addAttribute(GlobalAttributes.ID, "instance");
        System.out.println(instance.toString(true));
        String expResult = "<a href=\"Address\" id=\"instance\"></a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testALinkWithAddressAndTargetTiny() {
        Link instance = new Link("Address", "Target");
        instance.setTiny(true);
        instance.setID("instance");
        System.out.println(instance.toString(true));
        String expResult = "<a href=\"Address\" id=\"instance\" target=\"Target\"></a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }

    @Test
    public void testALinkWithAddressAndTargetAndChildrenTiny() {
        Link instance = new Link("Address", "Target");
        instance.setID("id");
        Paragraph p = new Paragraph("Child");
        p.setID("instance");
        instance.add(p);
        instance.setTiny(true);
        instance.addAttribute(GlobalAttributes.ID, "instance");
        System.out.println(instance.toString(true));
        String expResult = "<a href=\"Address\" id=\"id\" target=\"Target\"><p id=\"instance\">Child</p></a>";
        String result = instance.toString(true);
        assertEquals(expResult, result);
    }
}
