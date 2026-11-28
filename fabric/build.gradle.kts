plugins {
    id("net.fabricmc.fabric-loom")
}

base {
    archivesName.set("ForceExitOnShutdown-fabric")
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${property("fabric_loader_version")}")
}

sourceSets.main {
    java.srcDir("../src/fabric/java")
    java.srcDir("../src/common/java")
    resources.srcDir("../src/fabric/resources")
    resources.srcDir("../src/common/resources")
}

tasks.processResources {
    val props = mapOf(
        "modId" to rootProject.extra["modId"],
        "name" to rootProject.extra["name"],
        "description" to rootProject.extra["description"],
        "version" to version
    )
    filesMatching("fabric.mod.json") {
        expand(props)
    }
}

