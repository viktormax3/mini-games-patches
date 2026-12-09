# 🧩 Mini Games Patches

Morphe patches for various casual / mini games on Android (originally based on patches by [cancellara / totto357](https://github.com/totto357/mini-games-patches)).

## ❓ How to use these patches

Click the button below or manually add the repository URL in Morphe Manager: `https://github.com/viktormax3/mini-games-patches`

<a href="https://morphe.software/add-source?github=viktormax3/mini-games-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches

<!-- PATCHES_START -->
> **[v1.5.0-dev.1](https://github.com/viktormax3/mini-games-patches/releases/tag/v1.5.0-dev.1)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**14 patches** across **2 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**Cell Survivor**](PATCHES.md#cell-survivor-defenseroguelikecellshootsurvivor) | 9 | `2.23`, `2.20`, `2.15` | [`defense.roguelike.cell.shoot.survivor`](https://play.google.com/store/apps/details?id=defense.roguelike.cell.shoot.survivor) |
| 2 | [**Colony Flow**](PATCHES.md#colony-flow-comabicolonyflow) | 5 | `1.0.94`, `1.0.78`, `1.0.76` | [`com.abi.colony.flow`](https://play.google.com/store/apps/details?id=com.abi.colony.flow) |
<!-- PATCHES_END -->

### 🛠️ Build locally

```bash
./gradlew :patches:buildAndroid
```

The compiled `.mpp` file is output to `patches/build/libs/patches-*.mpp`.
