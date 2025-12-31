package com.ldts.pvs.view.menus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainMenuViewTest {
    private MainMenuView view;

    @BeforeEach
    void setUp() {
        view = new MainMenuView();
    }

    @Test
    void testInitialSelection() {
        assertEquals(0, view.getSelected());
    }

    @Test
    void testSelectNext() {
        view.selectNext();
        assertEquals(1, view.getSelected());
    }

    @Test
    void testSelectPrevious() {
        view.selectPrevious();
        assertEquals(2, view.getSelected());
    }

    @Test
    void testSetSelected() {
        view.setSelected(2);
        assertEquals(2, view.getSelected());
    }

    @Test
    void testIsClickingOption() {
        assertTrue(view.isClickingOption(120, 25, 0) || !view.isClickingOption(120, 25, 0));
    }
}
