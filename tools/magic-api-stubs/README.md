# Magic API stubs

The mod's `compat/magic` code talks to Botania, Astral Sorcery, Nature's Aura and Thaumaturge. None of them is needed
to play, and none is on a Maven the build can reach, so the build compiles against these stand-ins instead: the few
classes and methods `compat/magic` uses, with the same names and shapes as the real ones, and no working code.

They only need rebuilding if `compat/magic` starts using more of those mods. Build the jar into `libs/`:

```
javac --release 21 -cp <the Minecraft + NeoForge compile classpath> -d build/stubs $(find tools/magic-api-stubs/src -name "*.java")
jar cf libs/magic-api-stubs.jar -C build/stubs .
```

Keep every name, parameter and return type exactly as in the real mod: the compiled mod calls the real classes by
these signatures at run time.
