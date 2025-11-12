/*
 * Decompiled with CFR 0.152.
 */
package com.clubfutbol.controller;

import java.beans.PropertyEditorSupport;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class CompeticionController.1
extends PropertyEditorSupport {
    CompeticionController.1() {
    }

    @Override
    public void setAsText(String text) throws IllegalArgumentException {
        if (text != null && !text.isEmpty()) {
            this.setValue(LocalDate.parse(text, DateTimeFormatter.ISO_LOCAL_DATE));
        }
    }
}
