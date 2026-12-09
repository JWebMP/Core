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

import com.jwebmp.test.BaseTestClass;
import com.guicedee.modules.services.jsonrepresentation.IJsonRepresentation;
import com.guicedee.modules.services.jsonrepresentation.json.StaticStrings;
import com.jwebmp.core.base.ComponentFeatureBase;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/**
 * @author ged_m
 */
public class ComponentFeatureBaseTest extends BaseTestClass {

    public ComponentFeatureBaseTest() {}

    @Test
    public void testFeatureComponentBuild() {
        ComponentFeatureBase cfb = new ComponentFeatureBase(ComponentTypes.Abbreviation);
        cfb.setID("testComp");
        cfb.addFeature(getFeature());
        JsonNode json = json(cfb.toJson());
        Assertions.assertEquals("testComp", json.get("id").asText());
        Assertions.assertEquals(
                ComponentFeatureBase.class.getCanonicalName(),
                json.get("componentClass").asText());
        Assertions.assertFalse(json.get("renderAfterLoad").asBoolean());

        JsonNode feature = json.get("features").get(0);
        Assertions.assertEquals("featureTest", feature.get("id").asText());
        Assertions.assertEquals("Test Feature", feature.get("name").asText());
        Assertions.assertEquals(
                "Query Added" + StaticStrings.STRING_NEWLINE_TEXT,
                feature.get("queries").get(0).asText());
        ComponentFeatureBase featureComponent =
                (ComponentFeatureBase) cfb.getFeatures().iterator().next();
        Assertions.assertTrue(featureComponent.renderJavascript().toString().contains("Query Added"));
    }

    private JsonNode json(String value) {
        try {
            return IJsonRepresentation.getObjectMapper().readTree(value);
        } catch (Exception e) {
            throw new AssertionError("Feature JSON must be valid", e);
        }
    }
}
