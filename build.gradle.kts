plugins {
    id("team.cagayakegirls.scripts")
    id("dev.architectury.loom")
    id("maven-publish")
    alias(libs.plugins.modpublisher)
}

val minecraft_version: String by project
val mappings_version: String by project
val neoforge_version: String by project
val malilib_version: String by project
val litematica_version: String by project

val mod_id: String by project
val archives_base_name: String by project
val mod_version: String by project
val maven_group: String by project

base.archivesName = archives_base_name
version = "${mod_version}+mc${minecraft_version}"
group = maven_group

java {
    withSourcesJar()

    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://masa.dy.fi/maven")
    //maven("https://www.cursemaven.com")
    maven("https://maven.terraformersmc.com/releases/")
    maven("https://jitpack.io")
}

dependencies {
    minecraft("com.mojang:minecraft:${minecraft_version}")
    mappings(extraMappings.yarnWithPatch(mappings_version, "1.21+build.4"))
    implementation("com.google.code.findbugs:jsr305:3.0.2")

    neoForge("net.neoforged:neoforge:${neoforge_version}")

    modImplementation("team.cagayakegirls.mafglib:mafglib:${malilib_version}")
    modImplementation("team.cagayakegirls.forgematica:forgematica:${litematica_version}")
}

var generateModMetadata = tasks.register<ProcessResources>("generateModMetadata") {
    var replaceProperties = mapOf(
        "mafglib_version_range" to libs.versions.range.mafglib.get(),
        "forgematica_version_range" to libs.versions.range.forgematica.get(),
        "minecraft_version_range" to libs.versions.range.game.get(),
        "neoforge_version_range" to libs.versions.range.neoforge.get(),
        "fml_version_range" to libs.versions.range.fml.get(),
        "mod_id" to mod_id,
        "mod_name" to archives_base_name,
        "mod_version" to "${project.version}",
        "mod_link" to libs.versions.mod.link.get()
    )

    inputs.properties(replaceProperties)
    expand(replaceProperties)
    from("src/main/templates")
    into("build/generated/sources/modMetadata")
}

sourceSets.main.get().resources.srcDir(generateModMetadata)

tasks.withType<JavaCompile> {
    options.release.set(21)
}

tasks.jar {
    from("LICENSE") {
        rename { "${it}_${archives_base_name}"}
    }
}

publishing {
    publications {
        register<MavenPublication>("mavenJava") {
            artifactId = base.archivesName.get()

            from(components["java"])
        }
    }

    repositories {
        maven {
            name = "KTTMaven"
            url = uri("https://maven.kessokuteatime.work/releases")

            credentials {
                username = System.getenv("KTT_MAVEN_USERNAME")
                password = System.getenv("KTT_MAVEN_TOKEN")
            }
        }
    }
}

publisher {
    apiKeys {
        modrinth(System.getenv("MODRINTH_TOKEN"))
        curseforge(System.getenv("CURSEFORGE_TOKEN"))
    }

    curseID = "${libs.versions.platformId.curseforge.get()}"
    modrinthID = "${libs.versions.platformId.modrinth.get()}"
    versionType = "${libs.versions.version.type.get()}"
    changelog = file("CHANGELOG.md").readText(Charsets.UTF_8)
    projectVersion = "${project.version}"
    displayName = "${project.version}"
    gameVersions = listOf(minecraft_version)
    loaders = listOf(loom.platform.get().id())
    curseEnvironment = "${libs.versions.version.env.get()}"
    artifact.set(tasks.remapJar)
    addAdditionalFile(tasks.remapSourcesJar)
}
