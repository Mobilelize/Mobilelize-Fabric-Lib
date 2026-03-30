# Mobilelize Fabric Library

A personal Fabric bridge/wrapper library used across Mobilelize mods. Abstracts Minecraft internals for easier and consistent mod development.

---

## Publishing the Library

Run this in the library project to publish it to your local Maven repository:

```bash
./gradlew publishToMavenLocal
```

This builds the jar and installs it at:
```
~/.m2/repository/net/mobilelize/mobilelize-fabric-lib/
```

Do this every time you make changes to the library before building a mod that depends on it.

---

## Adding the Library to a Mod

**1. Add `mavenLocal()` to your mod's `build.gradle` repositories block:**

```groovy
repositories {
    mavenLocal()
    // ... other repos
}
```

**2. Add the dependency in `build.gradle`:**

```groovy
dependencies {
    modImplementation "net.mobilelize:mobilelize-fabric-lib:${project.mobilelize_lib_version}"
    include           "net.mobilelize:mobilelize-fabric-lib:${project.mobilelize_lib_version}"
}
```

`include` bundles the library inside the mod jar so users only need the mod jar — no separate library jar in their mods folder.

**3. Add the version to your mod's `gradle.properties`:**

```properties
mobilelize_lib_version=1.0.0+1.21
```

Replace `1.0.0+1.21` with the current library version. Check the library's `gradle.properties`:
- `lib_version` = e.g. `1.0.0`
- `minecraft_version` = e.g. `1.21`
- Combined: `lib_version+minecraft_version`

**4. Declare it as a dependency in your mod's `fabric.mod.json`:**

```json
"depends": {
    "mobilelize_fabric_lib": "*"
}
```

---

## Updating the Library

1. Make your changes in the library
2. Bump `lib_version` in `gradle.properties` if it's a breaking change
3. Run `./gradlew publishToMavenLocal`
4. Update `mobilelize_lib_version` in the mod's `gradle.properties`
5. Run this in the mod project to pick up the new version:

```bash
./gradlew --refresh-dependencies
```

---

## Versions

The version format is `lib_version+minecraft_version` (e.g. `1.0.0+1.21`).

| Property | File | Description |
|---|---|---|
| `lib_version` | `gradle.properties` | Library version — bump when API changes |
| `minecraft_version` | `gradle.properties` | Minecraft version this targets |

When porting to a new Minecraft version, update `minecraft_version` and `yarn_mappings` in `gradle.properties`, then republish.

---

## LzConfig — Config System

`LzConfig` is the base class for mod configs. Extend it, add public fields as your config values, and the library handles loading from and saving to a JSON file automatically.

### Basic usage

```java
public class MyConfig extends LzConfig {

    @Override
    public String directory() { return "config/MyMod"; }

    // Add as many fields as you want — these are your config values
    public boolean enabled = true;
    public String prefix = "&a[MOD]";
    public int radius = 4;
    public List<String> playerList = new ArrayList<>();
}
```

```java
// Load on startup — creates the file with defaults if it doesn't exist yet
static MyConfig config = LzConfig.load(MyConfig.class);

// Save after changing values
config.enabled = false;
config.save();

// Reload from disk
config = LzConfig.load(MyConfig.class);
```

The JSON file is saved at `{runDir}/{directory()}/{fileName()}.json`.
With the example above that's `.minecraft/config/MyMod/config.json`.

### Methods to override

All of these are optional — only override what you need to change.

| Method | Default | Description |
|---|---|---|
| `directory()` | `config/ClassName` | Folder path relative to the game run directory |
| `fileName()` | `config` | JSON file name without `.json` |
| `prettyPrint()` | `true` | Whether the JSON file is human-readable |
| `encoding()` | `UTF-8` | File encoding |
| `onLoad()` | _(empty)_ | Called after loading — use to apply a loaded value immediately |
| `onSave()` | _(empty)_ | Called before saving — use to prepare or clamp values |

### Example with callbacks

```java
public class MyConfig extends LzConfig {

    @Override
    public String directory() { return "config/MyMod"; }

    @Override
    public String fileName() { return "settings"; } // saves as settings.json

    @Override
    protected void onLoad() {
        // runs right after loading — good place to apply values
        SomeSystem.setEnabled(this.enabled);
    }

    @Override
    protected void onSave() {
        // runs right before saving — good place to clamp values
        if (this.radius < 0) this.radius = 0;
    }

    public boolean enabled = true;
    public int radius = 4;
}
```

### Notes

- The config class must have a no-arg constructor. The default constructor counts — you only need to add one if you defined another constructor.
- Fields must be `public` for Gson to serialize them.
- Any type Gson supports works as a field: primitives, `String`, `List`, `Map`, enums, and nested objects.
- If the JSON file is missing or corrupted, defaults are used and the file is recreated automatically.
