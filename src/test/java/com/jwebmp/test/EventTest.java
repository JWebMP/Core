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

package com.jwebmp.test;

import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.core.events.click.ClickAdapter;
import com.jwebmp.core.htmlbuilder.javascript.events.enumerations.EventTypes;
import io.smallrye.mutiny.Uni;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EventTest {
    private static final Duration TIMEOUT = Duration.ofSeconds(5);

    @Test
    void attachesAndRemovesAnEventFromItsComponent() {
        var component = new Paragraph<>("Event fixture");
        var event = new EchoClick();

        assertSame(component, component.addEvent(event));
        assertSame(component, event.getComponent());
        assertEquals(Set.of(event), component.getEventsFor(EventTypes.click));
        assertTrue(component.getEventsFor(EventTypes.change).isEmpty());

        assertSame(component, component.removeEvent(event));
        assertTrue(component.getEventsFor(EventTypes.click).isEmpty());
    }

    @Test
    void dispatchesClickParametersToTheResponse() {
        var call = new AjaxCall<>().setParameters(Map.of("quantity", "2"));
        var response = new AjaxResponse<>();

        new EchoClick().fireEvent(call, response).await().atMost(TIMEOUT);

        assertEquals(Map.of("acceptedQuantity", "2"), response.getDataReturns());
    }

    @Test
    void propagatesHandlerFailureWithoutAddingResponseData() {
        var response = new AjaxResponse<>();

        var error = assertThrows(IllegalArgumentException.class,
                () -> new EchoClick().fireEvent(new AjaxCall<>(), response).await().atMost(TIMEOUT));

        assertEquals("quantity is required", error.getMessage());
        assertTrue(response.getDataReturns().isEmpty());
    }

    @Test
    void retainsExplicitFollowUpEventOrder() {
        var event = new EchoClick();
        var first = new EchoClick().setID("first");
        var second = new EchoClick().setID("second");

        assertTrue(event.getRunEvents().isEmpty());
        assertSame(event, event.addOnDemandEvent(first).addOnDemandEvent(second));
        assertEquals(List.of(first, second), event.getRunEvents());
    }

    private static final class EchoClick extends ClickAdapter<EchoClick> {
        @Override
        public Uni<Void> onClick(AjaxCall<?> call, AjaxResponse<?> response) {
            return Uni.createFrom().voidItem().invoke(() -> {
                String quantity = call.getParameters().get("quantity");
                if (quantity == null) {
                    throw new IllegalArgumentException("quantity is required");
                }
                response.addDataResponse("acceptedQuantity", quantity);
            });
        }
    }
}
