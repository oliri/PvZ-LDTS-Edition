# Plants vs. Zombies : LDTS EDITION

**LDTS 2025/2026** - Group t12g09

A tower defense game implementation in Java with terminal-based graphics using Lanterna.

---

## Game Overview

Defend your lawn against waves of zombies by strategically placing plants. Manage sun resources, choose the right plants, and survive 10 increasingly difficult waves.

<div align="center">
  <img src="imgs/GamePreview.gif" alt="Game Grid" width="600"/>
  <p><em>Gif 1. Plants Vs. Zombies: LDTS Edition Sneak Peak</em></p>
</div>

---

## Features

### Game Modes

<div align="center">
  <img src="imgs/Instructions.png" alt="Instructions and Controls" width="600"/>
  <p><em>Fig 1. Instructions/Controls</em></p>
</div>

- **Plant Selection Phase**: Choose up to 9 plants before the game starts
- **Playing Phase**: Defend against zombie waves
- **Win/Loss System**: Complete 10 waves to win, zombies reach the house to lose

<div align="center">
  <img src="imgs/PlantSelection.png" alt="Plant Selection" width="500"/>
  <p><em>Fig 2. Plant selection screen</em></p>
</div>

### Arena

- **Grid**: 9 columns × 5 lanes
- **Lawnmowers**: One per lane, automatically activates when zombie reaches it (single use)
- **Sun System**: Start with 50 sun, spend to place plants

### Plants (10 Types)

**Offensive Plants:**
- **Peashooter** (100☀): Basic shooter
- **Repeater** (200☀): Shoots 2 peas
- **SnowPea** (175☀): Slows zombies
- **Chomper** (150☀): Instant kill, melee range

**Defensive Plants:**
- **WallNut** (50☀): Blocks zombies
- **TallNut** (125☀): Stronger wall

**Resource Plants:**
- **Sunflower** (50☀): Generates sun
- **TwinSunflower** (150☀): Generates more sun

**Support:**
- **Torchwood** (175☀): Powers up peas passing through
- **PotatoMine** (25☀): Explodes on contact (delayed activation)

### Zombies (7 Types)

- **Basic Zombie**: Standard slow zombie
- **Conehead Zombie**: More durable
- **Bucket Zombie**: Very durable
- **Football Zombie**: Fast and strong
- **Newspaper Zombie**: Gets faster when newspaper destroyed
- **Dancing Zombie**: Special abilities
- **Gargantuar**: Boss zombie with massive health

### Wave System

Progressive difficulty across 10 waves:
- **Waves 1-2**: Basic zombies only
- **Waves 3-5**: Conehead zombies appear
- **Waves 6-10**: Bucket and Football zombies
- **Waves 11+**: All zombie types including Gargantuar

Spawn rate and zombie count increase each wave.

### Projectiles

- **Normal Pea**: Standard damage
- **Frozen Pea**: Slows zombies
- **Fire Pea**: Enhanced damage (from Torchwood)

---

## Technical Implementation

### Architecture

- **Collision System**: Projectile-zombie, zombie-plant, zombie-lawnmower detection
- **Sprite Rendering**: 32×32 pixel custom sprites

### Components

- **GameController**: Main game loop and state management
- **WaveController**: Zombie spawning and wave progression
- **CollisionController**: Entity interaction handling
- **ArenaView**: Grid and entity rendering
- **HUDView**: Sun counter and wave information
- **PlantSelectionView**: Pre-game plant selection menu

---

## UML Class Diagram

```mermaid
classDiagram
    %% Controllers
    class GameController {
        -Arena arena
        -GameState gameState
        -WaveController waveController
        -CollisionController collisionController
        +run()
        +update(deltaTime)
    }
    
    class WaveController {
        -Arena arena
        -int currentWave
        +startWave(waveNumber)
        +update(currentTime)
        +isWaveComplete()
    }
    
    class CollisionController {
        +checkCollisions(lane)
    }
    
    %% Model - Game
    class GameState {
        -int sunCount
        -GamePhase phase
        -List~Plant~ hotbar
        +addSun(amount)
        +spendSun(amount)
        +win()
        +lose()
    }
    
    class Arena {
        -List~Lane~ lanes
        -int width
        -int height
        +getLane(index)
        +placePlant(plant, laneIndex)
        +spawnZombie(zombie, laneIndex)
    }
    
    class Lane {
        -Tile[] tiles
        -LawnMower lawnMower
        -List~Zombie~ zombies
        -List~Projectile~ projectiles
        +addPlant(plant)
        +addZombie(zombie)
        +updateEntities(deltaTime)
    }
    
    class Tile {
        -Position position
        -Plant plant
        +isEmpty()
        +setPlant(plant)
    }
    
    class LawnMower {
        -boolean used
        -boolean active
        +activate()
        +update(deltaTime)
    }
    
    %% Model - Entities
    class GameEntity {
        <<abstract>>
        #Position position
        #boolean alive
        +update(deltaTime)
    }
    
    class Plant {
        <<abstract>>
        -int health
        -int cost
        +takeDamage(amount)
    }
    
    class Zombie {
        <<abstract>>
        -int health
        -int damage
        -int speed
        +takeDamage(amount)
    }
    
    class Projectile {
        <<abstract>>
        -int damage
        -int speed
    }
    
    %% Views
    class ArenaView {
        -PlantRenderer plantRenderer
        -ZombieRenderer zombieRenderer
        +draw(graphics, arena)
    }
    
    class HUDView {
        +draw(graphics, gameState)
    }
    
    %% Relationships
    GameController --> Arena
    GameController --> GameState
    GameController --> WaveController
    GameController --> CollisionController
    
    Arena --> Lane
    Lane --> Tile
    Lane --> LawnMower
    Lane --> Zombie
    Lane --> Projectile
    
    Tile --> Plant
    
    Plant --|> GameEntity
    Zombie --|> GameEntity
    Projectile --|> GameEntity
    LawnMower --|> GameEntity
    
    ArenaView --> Arena
    HUDView --> GameState
```

---

## Testing

Comprehensive unit test suite covering core game mechanics:

### Test Coverage

<div align="center">
  <img src="imgs/testPackages.png" alt="Test Packages" width="700"/>
  <p><em>Test organization by package structure</em></p>
</div>

<div align="center">
  <img src="imgs/testClasses.png" alt="Test Classes" width="700"/>
  <p><em>Individual test classes and methods (26 tests total)</em></p>
</div>

**Test Suites:**
- `GameStateTest` - Sun management, game phases, win/lose conditions
- `ArenaTest` - Grid initialization, bounds checking, lawnmower verification  
- `LaneTest` - Entity management, plant placement
- `LawnMowerTest` - Activation mechanics, movement, single-use validation
- `EntityTest` - Plant/Zombie behavior, damage system

---

## Evaluation

- Henrique Oliveira - up202403883@up.pt - 50%
- Rodrigo Pina - up202404436@up.pt - 50%
  
---

**FEUP - Faculdade de Engenharia da Universidade do Porto**  
Laboratório de Desenho e Teste de Software
