package com.jwebmp.test.core.base.html;

import com.jwebmp.core.base.html.Form;
import com.jwebmp.core.base.html.Label;
import com.jwebmp.core.base.html.inputs.InputTextType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LabelTest {
    @Test
    void usesTheInputIdentifierAndClearsTheAssociation() {
        var input = new InputTextType<>().setID("customer-name");
        var label = new Label<>("Customer name", input);
        assertSame(input, label.getForInputComponent());
        assertTrue(label.toString(true).contains("for=\"customer-name\""));

        label.setForInputComponent(null);
        assertNull(label.getForInputComponent());
        assertFalse(label.toString(true).contains(" for="));
    }

    @Test
    void legacyFormAssociationUsesTheAssignedForm() {
        var form = new Form<>().setID("customer-form");
        var label = new Label<>("Customer name");
        label.setForFormComponent(form);
        assertSame(form, label.getForFormComponent());
        assertTrue(label.toString(true).contains("form=\"customer-form\""));

        label.setForFormComponent(null);
        assertNull(label.getForFormComponent());
        assertFalse(label.toString(true).contains(" form="));
    }
}
