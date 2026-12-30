# MCCI Fishing Messages Mod

[![Modrinth Latest Version][mrdl-img2]][mrdl-url] [![Modrinth Downloads][mrdl-img]][mrdl-url] [![Github-file-size]][mrdl-url] [![Modrinth Followers][mrdl-img3]][mrdl-url] [![github-last-commit]][mrdl-url] [![GitHub Contributers][github-contriuters-img]][github-contrib-url] [![GitHub License][github-lic-img]][github-lic-url]


A Minecraft MCCI Mod to separate fishing events from the main chat.

Please report any bugs by opening an [issue](https://github.com/DeFlanko/MCC-Fishing-Messages-Box/issues).

## Installation 
Download the [latest version](https://modrinth.com/mod/mcc-fishing-messages-mod) of the mod and place it in your `mods` folder.

The following mods are required to be installed (dependencies):

### 26.4.x
* [Fabric Loader 0.20.1+](https://fabricmc.net/use/installer/)
* [Fabric API for 26.4](https://modrinth.com/mod/fabric-api)
* [YACL 3.9.9+ for 26.4](https://modrinth.com/mod/yacl)

### 26.1
* [Fabric API v0.147+](https://modrinth.com/mod/fabric-api/version/0.147.0+26.1.2)
* [Yacl v3.9+](https://modrinth.com/mod/yacl/version/3.9.0+26.1-fabric)

### 1.21.11
* [Fabric API v0.140+](https://modrinth.com/mod/fabric-api/version/0.140.2+1.21.11)
* [Yacl v3.8+](https://modrinth.com/mod/yacl/version/3.8.1+1.21.11-fabric)

### 1.21.8
* [Fabric API v0.131+](https://modrinth.com/mod/fabric-api/version/0.131.0+1.21.8)
* [Yacl v3.7+](https://modrinth.com/mod/yacl/version/3.7.1+1.21.6-fabric)

### 1.21.5
* [Fabric API v0.124+](https://modrinth.com/mod/fabric-api/version/0.124.2+1.21.5)
* [Yacl v3.6.6+](https://modrinth.com/mod/yacl/version/3.6.6+1.21.5-fabric)

### 1.21.4
* [Fabric API v0.118+](https://modrinth.com/mod/fabric-api/version/0.118.5+1.21.4)
* [Yacl v3.6.2+](https://modrinth.com/mod/yacl/version/3.6.2+1.21.4-fabric)


## Building from source
Use JDK 25 and run:

```powershell
.\gradlew.bat build
```

The mod JAR is written to `build\libs`. Copy the JAR without `-sources` in its name to your `mods` folder.


## Configuration
`.minecraft\config\mccfishingmessages.json`


## Use
Press `F9` to toggle.

Press `[` and `]` to scale text.

Press `(R)Alt` to adjust window size and position.

Click the `Fishing Messages` box then mouse wheel to scroll though messages.

Mac Users: set `sillymacdisplay` to `true` in the config file to enable the mod.

TODO: support for ModMenu

![image](https://github.com/DeFlanko/MCC-Fishing-Messages-Box/blob/main/github_assets/Animation.gif)


## Project Contributors
<a href="https://github.com/DeFlanko/MCC-Fishing-Messages-Box/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=DeFlanko/MCC-Fishing-Messages-Box" />
</a>


 <!--Badges-->

[mrdl-img]: https://img.shields.io/modrinth/dt/n6bUWXx1
[mrdl-img2]: https://img.shields.io/modrinth/v/n6bUWXx1
[mrdl-img3]: https://img.shields.io/modrinth/followers/n6bUWXx1
[mrdl-url]: https://modrinth.com/mod/mcc-fishing-messages-mod

[github-last-commit]: https://img.shields.io/github/last-commit/deflanko/MCC-Fishing-Messages-Box.svg?style=flat-rounded-square
[github-file-size]:https://img.shields.io/github/languages/code-size/DeFlanko/MCC-Fishing-Messages-Box.svg?color=purple&style=flat-rounded-square
[github-contriuters-img]: https://img.shields.io/github/contributors/deflanko/MCC-Fishing-Messages-Box
[github-contrib-url]: https://github.com/DeFlanko/MCC-Fishing-Messages-Box/graphs/contributors
[github-lic-img]: https://img.shields.io/github/license/deflanko/MCC-Fishing-Messages-Box
[github-lic-url]: https://github.com/DeFlanko/MCC-Fishing-Messages-Box?tab=CC0-1.0-1-ov-file
