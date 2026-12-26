# Training Aura — Minecraft 26.3 / Fabric

This is a source project, not a prebuilt JAR. It is a client-side single-player training helper:
- Press **R** to toggle.
- Targets visible hostile mobs only, within 3.5 blocks.
- Fixed nominal attack interval: 10 client ticks.
- Does not target real players or automate PvP.

## Build without installing Java or Gradle on your computer

The included GitHub Actions workflow builds the project on a hosted runner with Java 25 and Gradle 9.6.

1. Create a repository on GitHub and upload the contents of this ZIP (not the ZIP file itself).
2. Open the repository's **Actions** tab.
3. Select **Build mod JAR**, then choose **Run workflow**. A push to `main` also starts a build.
4. When the run finishes, open it and download the artifact named `training-aura-minecraft-26.3`.
5. Extract the downloaded artifact and put the `.jar` in your Minecraft `mods` folder.

The build uses Minecraft 26.3, Fabric Loader 0.19.3, Fabric API 0.165.0+26.3, Loom 1.17.21, Java 25 and Gradle 9.6.

## Important
The workflow automates compilation, but this project has not been compiled or runtime-tested in this environment. If the build fails, open the failed workflow and share the first compiler error so the source can be corrected. A successful compile does not guarantee compatibility with every server or modpack.
