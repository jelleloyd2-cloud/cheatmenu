CHEAT MENU (Fabric, Minecraft 1.21.1, client-side)

Bouwen:
  1. Installeer JDK 21.
  2. In deze map:  gradle wrapper   (of kopieer gradlew/gradle/ uit de Fabric example mod)
  3. ./gradlew build   -> jar staat in build/libs/cheatmenu-1.0.0.jar
  4. Zet de jar in .minecraft/mods samen met Fabric Loader 1.21.1 + Fabric API.
  Of test direct met:  ./gradlew runClient

Gebruik:
  Right Shift = menu. Klik op een module om aan/uit te zetten.
  Keybind aanpassen: Opties > Besturing > Cheat Menu.
  Freecam: WASD + spatie (omhoog) + shift (omlaag), muis = kijken.

Let op:
  - Xray werkt NIET met Sodium/Iris (die vervangen de vanilla-renderer). Gebruik vanilla.
  - Alleen voor singleplayer. Op servers kan het tot een ban leiden.
Build opnieuw testen.
