package com.ldts.pvs.view.menus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InstructionsViewTest {
    private InstructionsView view;

    @BeforeEach
    void setUp() {
        view = new InstructionsView();
    }

    @Test
    void testViewExists() {
        assertNotNull(view);
    }
}
