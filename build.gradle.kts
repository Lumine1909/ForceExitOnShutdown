plugins {
    java
    base
}

extra.set("modId", "forceexitonshutdown")
extra.set("name", "ForceExitOnShutdown")
extra.set("description", "Fix minecraft crash on shutdown due to watchdog killing non-daemon thread by adding System.exit(0)")

allprojects {
    apply {
        plugin("java")
    }

    group = providers.gradleProperty("maven_group").get()
    version = providers.gradleProperty("mod_version").get()

    java {
        withSourcesJar()
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }

    tasks.withType<JavaCompile>().configureEach {
        options.release = 25
    }
}

tasks{
    register<Jar>("universalJar") {
        group = "build"
        description = "Merges the Fabric and NeoForge jars into a universal jar."
        archiveBaseName.set("ForceExitOnShutdown")
        archiveClassifier.set("")

        dependsOn(":fabric:jar", ":neoforge:jar")
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
        from({
            project(":fabric").tasks.named<Jar>("jar").get().archiveFile.map { zipTree(it) }
        })
        from({
            project(":neoforge").tasks.named<Jar>("jar").get().archiveFile.map { zipTree(it) }
        })
    }
    assemble {
        dependsOn("universalJar")
    }
}

