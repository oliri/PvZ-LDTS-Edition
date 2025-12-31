package com.ldts.pvs.model.game;

import com.ldts.pvs.model.entities.plants.Plant;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private int sunCount;
    private List<Class<? extends Plant>> hotbar;
    private List<Class<? extends Plant>> selectedPlants; // For plant selection screen
    private int selectedHotbarIndex; // -1 = shovel, 0-8 = plant slot
    private int currentWave;
    private GamePhase phase;

    public GameState() {
        this.sunCount = 50; // Starting sun
        this.hotbar = new ArrayList<>();
        this.selectedPlants = new ArrayList<>();
        this.selectedHotbarIndex = -1;
        this.currentWave = 0;
        this.phase = GamePhase.MAIN_MENU; // Start at main menu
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

    // Phase transitions
    public void setPhase(GamePhase phase) {
        this.phase = phase;
    }

    public void startPlantSelection() {
        this.phase = GamePhase.PLANT_SELECTION;
        this.selectedPlants.clear();
    }

    public void startPlaying() {
        this.phase = GamePhase.PLAYING;
        this.hotbar = new ArrayList<>(selectedPlants);
    }

    public void win() {
        this.phase = GamePhase.WON;
    }

    public void lose() {
        this.phase = GamePhase.LOST;
    }

    // Plant selection
    public void togglePlantSelection(Class<? extends Plant> plantClass) {
        if (selectedPlants.contains(plantClass)) {
            selectedPlants.remove(plantClass);
        } else if (selectedPlants.size() < 9) {
            selectedPlants.add(plantClass);
        }
    }

    public boolean isPlantSelected(Class<? extends Plant> plantClass) {
        return selectedPlants.contains(plantClass);
    }

    public int getPlantSelectionNumber(Class<? extends Plant> plantClass) {
        return selectedPlants.indexOf(plantClass) + 1; // 1-indexed
    }

    public List<Class<? extends Plant>> getSelectedPlants() {
        return selectedPlants;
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
