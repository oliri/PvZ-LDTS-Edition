package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Arena;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.Sunflower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class GeneratorPlantTest {
    private Sunflower plant;

    @Mock
    private Arena arena;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        plant = new Sunflower(new Position(3, 2));
    }

    @Test
    void testSetArena() {
        plant.setArena(arena);
    }

    @Test
    void testUpdateGeneratesSun() {
        plant.setArena(arena);
        plant.update(25000);
    }

    @Test
    void testGenerateIntervalRespected() {
        plant.setArena(arena);
        plant.update(5000);
        plant.update(5000);
    }
}
