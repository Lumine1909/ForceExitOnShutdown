plugins {
    id("net.neoforged.moddev")
}

base {
    archivesName.set("ForceExitOnShutdown-neoforge")
}

neoForge {
    version = property("neoforge_version") as String
    mods.create("forceexitonshutdown") {
        sourceSet(sourceSets.main.get())
    }
}

sourceSets.main {
    java.srcDir("../src/neoforge/java")
    java.srcDir("../src/common/java")
    resources.srcDir("../src/neoforge/resources")
    resources.srcDir("../src/common/resources")
}

tasks.processResources {
    val props = mapOf(
        "modId" to rootProject.extra["modId"],
        "name" to rootProject.extra["name"],
        "description" to rootProject.extra["description"],
        "version" to version
    )
    filesMatching("META-INF/neoforge.mods.toml") {
        expand(props)
    }
}
