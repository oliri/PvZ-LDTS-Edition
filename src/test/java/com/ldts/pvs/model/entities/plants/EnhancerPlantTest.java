package com.ldts.pvs.model.entities.plants;

import com.ldts.pvs.model.arena.Lane;
import com.ldts.pvs.model.arena.Position;
import com.ldts.pvs.model.entities.plants.impl.Torchwood;
import com.ldts.pvs.model.entities.projectiles.impl.Pea;
import com.ldts.pvs.model.entities.projectiles.impl.FrozenPea;
import com.ldts.pvs.model.entities.projectiles.Projectile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EnhancerPlantTest {
    private Torchwood plant;

    @Mock
    private Lane lane;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        plant = new Torchwood(new Position(6, 3));
    }

    @Test
    void testSetLane() {
        plant.setLane(lane);
    }

    @Test
    void testUpdate() {
        when(lane.getProjectiles()).thenReturn(new ArrayList<>());
        plant.setLane(lane);
        plant.update(100);
    }

    @Test
    void testTransformPea() {
        List<Projectile> projectiles = new ArrayList<>();
        projectiles.add(new Pea(new Position(6, 3)));
        when(lane.getProjectiles()).thenReturn(projectiles);
        plant.setLane(lane);
        plant.update(100);
    }

    @Test
    void testTransformFrozenPea() {
        List<Projectile> projectiles = new ArrayList<>();
        projectiles.add(new FrozenPea(new Position(6, 3)));
        when(lane.getProjectiles()).thenReturn(projectiles);
        plant.setLane(lane);
        plant.update(100);
    }
}
