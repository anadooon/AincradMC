# Aincrad Mod — Progreso de Desarrollo

**Entorno verificado (Fase 0):**
- **Minecraft:** 26.3
- **NeoForge:** 26.3.0.119 (ModDevGradle 2.0.151)
- **Gradle:** 9.2.1
- **Java:** 25.0.5.1 (Eclipse Adoptium Temurin)
- **Python / Pillow:** Python 3.15 + Pillow 13.0.0

---

## Fase 0 — Auditoría y Diseño Base
- [x] Inspeccionar workspace (`build.gradle`, `settings.gradle`, `gradle.properties`, `gradlew --version`)
- [x] Verificar Java 25, Gradle 9.2.1, NeoForge 26.3.0.119, Python 3.15 y Pillow 13.0.0
- [x] Crear `PROGRESS.md` con checklist detallado
- [x] Crear `data_manifest.json` con los 10 pisos, paletas, flora, mobs, jefes y armas

## Fase 1 — Core, Datos, Red y Assets Pipeline
- [x] Actualizar `gradle.properties` (`mod_group_id=com.anadooon.aincrad`) y `neoforge.mods.toml`
- [x] Estructura de paquetes base (`com.anadooon.aincrad.*`) y `AincradMod`
- [x] Configuraciones (`AincradServerConfig`, `AincradClientConfig`)
- [x] Datos persistentes (`AincradWorldData`, `PlayerSaoData`, `PartyManager`)
- [x] Paquetes de red validados en servidor (`SyncPlayerSaoDataPacket`, `TriggerSwordSkillPacket`, `TeleportFloorPacket`, `PartyActionPacket`, `ShopTransactionPacket`, `SwitchAlertPacket`)
- [x] Script `tools/generate_assets.py` (base UI + armas tier 1 + cristales + validación automática)
- [x] Traducciones base `es_es.json` y `en_us.json`
- [x] Compilación `./gradlew build` en verde

## Fase 2 — UI, HUD, Menús y Economía
- [x] `SaoHudOverlay` (hexágono/barra jugador, HP dinámico, cursor, lista Party)
- [x] `BossBarOverlay` (múltiples barras apiladas con contador `x3`, `x2`, `x1`)
- [x] `SwitchAlertOverlay`
- [x] `SaoMenuScreen` (tabs Stats, Equipment, Items/Cristales, Party, Floor Teleport)
- [x] `ColManager` y economía base
- [x] `DeathHandler` + `DeathShardsParticle` + modos de muerte configurables
- [x] Cristales funcionales (Healing, Antidote, Teleport)
- [x] Compilación `./gradlew build` en verde

## Fase 3 — Combate, Armas y Sword Skills
- [x] `SaoWeaponItem` (1H, Rapier, Daga, 2H, icónicas) y `SaoArmorItem`
- [x] `SwordSkill`, `SwordSkillRegistry` (Slant, Vertical, Horizontal, Sonic Leap, Rage Spike, Linear, Starburst Stream)
- [x] `SwordSkillHandler` (cooldown, post-motion delay, impulso servidor, impacto geométrico)
- [x] `SwordSkillTrailRenderer` + `SkillSlashParticle` + `PlayerCursorRenderer`
- [x] `DualWieldHandler` y `SwitchMechanicHandler`
- [x] `ForgeUpgradeService` (+1 a +10)
- [x] Compilación `./gradlew build` en verde

## Fase 4 — Vertical Slice Completo del Piso 1
- [ ] Dimensión `aincrad:floor_1` y bioma de praderas luminosas
- [ ] Flora del Piso 1 (`SaoPlantBlock`, `SaoTallPlantBlock`, árboles/arbustos) + worldgen
- [ ] Bloques de ciudad y mazmorra (`CityStoneBlock`, `DungeonWallBlock`, `TeleportGateBlock`, `BossDoorBlock`, `ForgeAnvilBlock`)
- [ ] `SafeZoneHandler` y `BossRoomTrigger`
- [ ] Generación determinista de Ciudad de los Inicios y Sala del Jefe
- [ ] Mobs del Piso 1 (Jabalí frenético, Kobold) y Jefe _Illfang the Kobold Lord_ (3 barras + fases)
- [ ] NPCs (Merchant, Blacksmith, Quest) y `ShopScreen`
- [ ] Compilación `./gradlew build` y verificación de assets al 100%

## Fase 5 — Expansión a Pisos 2–10
- [ ] Dimensiones, biomas y worldgen de pisos 2–10 parametrizados por `FloorDefinition` y `data_manifest.json`
- [ ] Flora exclusiva, bloques arquitectónicos y recetas de alquimia/herboristería por piso
- [ ] Armas de progresión, drops raros y armaduras por piso
- [ ] Pools de mobs y los 9 jefes restantes con mecánicas de fase
- [ ] Compilación `./gradlew build` y auditoría completa de JSON/texturas

## Fase 6 — Audio, Pulido y QA Final
- [ ] `tools/generate_sounds.py` + `sounds.json`
- [ ] Auditoría de separación cliente/servidor (aptitud para servidor dedicado)
- [ ] Revisión de claves de idioma `es_es.json` / `en_us.json`
- [ ] `./gradlew build` y `./gradlew runData` en verde
- [ ] `README.md` técnico con comandos, configuración e instalación en servidor
