package com.ldts.pvs.view;

import com.ldts.pvs.model.game.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HUDViewTest {
    private HUDView view;

    @BeforeEach
    void setUp() {
        view = new HUDView();
    }

    @Test
    void testViewCreation() {
        assertNotNull(view);
    }

    @Test
    void testDraw() {
        GameState gameState = new GameState();
        // view.draw(...) requires TextGraphics mock
    }
}
