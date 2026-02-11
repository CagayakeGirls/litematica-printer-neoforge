<center><div align="center">

<img height="100" src="src/main/resources/icon.png" width="100"/>

# ForgematicaPrinter for NeoForge

LitematicaPrinter unofficial NeoForge port.

<img alt="neoforge" height="56" src="https://raw.githubusercontent.com/KessokuTeaTime/badges-extra/main/assets/cozy/supported/neoforge_vector.svg">

<a href="https://modrinth.com/mod/mafglib">
<img alt="modrinth" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/available/modrinth_vector.svg">
</a>
<a href="https://www.curseforge.com/minecraft/mc-mods/mafglib">
<img alt="curseforge" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/available/curseforge_vector.svg">
</a>

</div></center>

This extension adds printing functionality for [Forgematica](https://github.com/maruohon/forgematica).
Printer allows players to build big structures more quickly by automatically placing the correct blocks around you.

[Original Repo Readme](Original-README.md)

## How to use in Minecraft
See [this](https://github.com/sakura-ryoko/litematica-printer?tab=readme-ov-file#how-to-use)

## Development

This mod use KessokuTeaTime maven

```gradle
repositories {
    maven { url 'https://maven.kessokuteatime.work/releases' }
}

dependencies {
    modImplementation "team.cagayakegirls.forgematica:forgematica-printer:${forgematicaprinter_version}"
}
```

> Note: "${forgematicaprinter_version}" can be found in [Releases](https://github.com/CagayakeGirls/litematica-printer-neoforge/releases)

## Compiling
- Clone the repository
- Open a command prompt/terminal to the repository directory
- run 'gradlew build'
- The built jar file will be in build/libs/

## Credits
- [aleksilassila/litematica-printer](https://github.com/aleksilassila/litematica-printer)
- [sakura-ryoko/litematica-printer](https://github.com/sakura-ryoko/litematica-printer)