# NIGHTFALL CLIENT

Fabric client-side utility and visual-demo mod for Minecraft Java 1.21.11.

## Build
Requires Java 21 and Gradle. Run:

```sh
gradle build
```

The remapped mod JAR is produced in `build/libs/`.

## Controls
- **Right Shift**: open the ClickGUI
- **Right-click a module row**: toggle its demo state
- **Escape**: close the GUI

## Scope
This starter build focuses on the ClickGUI, module categories, and harmless client-side display/demo toggles. Combat and exploit-category entries are explicitly placeholders; they do not automate attacks, manipulate packets, bypass anti-cheat, or provide multiplayer advantages.

Builds are checked by the GitHub Actions workflow on pushes to `main`.
