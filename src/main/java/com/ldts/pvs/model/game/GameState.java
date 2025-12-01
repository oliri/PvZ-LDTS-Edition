package com.ldts.pvs.model.game;

import com.ldts.pvs.model.entities.plants.Plant;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    public enum GamePhase {
        PLANT_SELECTION,
        PLAYING,
        WON,
        LOST
    }

    private int sunCount;
    private List<Class<? extends Plant>> hotbar;
    private int selectedHotbarIndex; // -1 = shovel, 0-8 = plant slot
    private int currentWave;
    private GamePhase phase;

    public GameState() {
        this.sunCount = 50; // Starting sun
        this.hotbar = new ArrayList<>();
        this.selectedHotbarIndex = -1;
        this.currentWave = 0;
        this.phase = GamePhase.PLANT_SELECTION;
    }

    public void addSun(int amount) {
        this.sunCount += amount;
    }

    public boolean spendSun(int amount) {
        if (sunCount >= amount) {
            sunCount -= amount;
            return true;
        }
        return false;
    }

    public void setHotbar(List<Class<? extends Plant>> plants) {
        if (plants.size() > 9) {
            throw new IllegalArgumentException("Hotbar can only hold 9 plants");
        }
        this.hotbar = new ArrayList<>(plants);
    }

    public void selectHotbarSlot(int index) {
        if (index < -1 || index >= hotbar.size()) {
            throw new IllegalArgumentException("Invalid hotbar index: " + index);
        }
        this.selectedHotbarIndex = index;
    }

    public void selectShovel() {
        this.selectedHotbarIndex = -1;
    }

    public boolean isShovelSelected() {
        return selectedHotbarIndex == -1;
    }

    public Class<? extends Plant> getSelectedPlant() {
        if (selectedHotbarIndex >= 0 && selectedHotbarIndex < hotbar.size()) {
            return hotbar.get(selectedHotbarIndex);
        }
        return null;
    }

    public void startPlaying() {
        this.phase = GamePhase.PLAYING;
    }

    public void win() {
        this.phase = GamePhase.WON;
    }

    public void lose() {
        this.phase = GamePhase.LOST;
    }

    public void nextWave() {
        this.currentWave++;
    }

    // Getters
    public int getSunCount() {
        return sunCount;
    }

    public List<Class<? extends Plant>> getHotbar() {
        return hotbar;
    }

    public int getSelectedHotbarIndex() {
        return selectedHotbarIndex;
    }

    public int getCurrentWave() {
        return currentWave;
    }

    public GamePhase getPhase() {
        return phase;
    }
}
