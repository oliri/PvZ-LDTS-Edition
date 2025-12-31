package com.ldts.pvs.view;

import com.ldts.pvs.model.arena.Arena;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class ArenaViewTest {
    private ArenaView view;

    @Mock
    private SpriteImageLoader spriteLoader;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        view = new ArenaView(spriteLoader);
    }

    @Test
    void testViewCreation() {
        assertNotNull(view);
    }

    @Test
    void testDraw() {
        Arena arena = new Arena(12, 5, 5);
        // view.draw(...) - requires TextGraphics mock
    }
}
