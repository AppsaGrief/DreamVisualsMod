# DreamVisuals — Fabric 1.21.11

Клиентский визуальный мод в стиле Pulse Visuals.

## Модули
- **Info HUD** — ник, FPS, пинг + watermark DreamVisuals
- **Fullbright**
- **Jump Circles**
- **Trails**
- **Hit Particles**
- **Target HUD**
- **Keystrokes**
- **Custom Crosshair**

**GUI** — клавиша `Home`

## Сборка через GitHub Actions (самый простой способ)

1. Создай новый репозиторий на GitHub
2. Загрузи все файлы из этой папки
3. Перейди во вкладку **Actions** → запусти workflow **Build DreamVisuals**
4. После сборки скачай артефакт **DreamVisuals-1.21.11** (там будет `.jar`)
5. Положи jar в папку `mods` вместе с [Fabric API](https://modrinth.com/mod/fabric-api) для 1.21.11

## Локальная сборка

```bash
# Нужен JDK 21
./gradlew build
# JAR: build/libs/dream-visuals-1.0.0.jar
```
