package com.ldts.pvs.view.menus;

import com.ldts.pvs.model.game.GamePhase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultMenuViewTest {
    private ResultMenuView view;

    @BeforeEach
    void setUp() {
        view = new ResultMenuView();
    }

    @Test
    void testSelectNext() {
        view.selectNext();
        assertEquals(1, view.getSelected());
    }

    @Test
    void testSelectPrevious() {
        view.selectPrevious();
        assertEquals(1, view.getSelected());
    }
}
