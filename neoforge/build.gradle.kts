plugins {
    id("net.frozenblock.triangle.neoforge")
    id("org.quiltmc.gradle.licenser")
    checkstyle
}

checkstyle {
    configFile = rootProject.file("checkstyle.xml")
    toolVersion = "10.20.2"
}

val subproject_prefix: String by project
val maven_group: String by project
val archives_base_name: String by project

val frozenlib_version: String by project
val cloth_config_version: String by project
val copperpipes_version: String by project
val terrablender_version_neoforge: String by project
val biolith_version: String by project

val sodium_version: String by project
val run_sodium: String by project
val shouldRunSodium = run_sodium == "true"

val iris_version: String by project
val run_iris: String by project
val shouldRunIris = run_iris == "true"

group = maven_group

repositories {
    maven("https://maven.neoforged.net/releases") { name = "NeoForged" }
    flatDir {
        dirs("libs")
    }
}

neoforge {
    dependOn(project(":$subproject_prefix-common"))
    accessWidener(project(":$subproject_prefix-common"))
}

neoForge {
    accessTransformers {} // Required for transitive AW to apply!
}

dependencies {
    // FrozenLib
    api("net.frozenblock:frozenlib-neoforge:$frozenlib_version")?.let {
        accessTransformers(it)
        interfaceInjectionData(it)
    }

    // Simple Copper Pipes
    compileOnlyApi("net.lunade:simple_copper_pipes-neoforge:$copperpipes_version")

    // Cloth Config
    implementation("me.shedaniel.cloth:cloth-config-neoforge:$cloth_config_version")

    // TerraBlender
    compileOnly("maven.modrinth:terrablender:$terrablender_version_neoforge")

    // Biolith
    // FIXME: Wait for Biolith to update
    compileOnly("com.terraformersmc:biolith-fabric:$biolith_version")

    // Sodium
    if (shouldRunSodium) {
        implementation("net.caffeinemc:sodium-neoforge-mod:$sodium_version")
        implementation("net.caffeinemc:sodium-neoforge:$sodium_version")
    } else {
        compileOnly("net.caffeinemc:sodium-neoforge-mod:$sodium_version")
        compileOnly("net.caffeinemc:sodium-neoforge:$sodium_version")
    }

    // Iris
    if (shouldRunIris)
        implementation("maven.modrinth:iris:$iris_version-neoforge")
    else
        // FIXME: Wait for Iris to update
        compileOnly("maven.modrinth:iris:$iris_version-fabric")
}

val githubActions: Boolean = System.getenv("GITHUB_ACTIONS") == "true"
val licenseChecks: Boolean = githubActions

tasks {
    license {
        if (licenseChecks) {
            rule(rootProject.file("codeformat/HEADER"))

            include("**/*.java")
        }
    }

    processResources {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

val sourcesJar: Jar by tasks
val javadocJar: Jar by tasks

val dev by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = true
}

tasks {
    artifacts {
        archives(jar)
        archives(sourcesJar)
        add("dev", jar)
    }
}

upload {
    curseforge {
        dependencies {
            required("frozenlib")
            required("cloth-config")
            optional("biolith")
            optional("simple-copper-pipes")
            optional("trailier-tales")
            optional("glowtone")
            optional("the-copperier-age")
        }
    }

    modrinth {
        dependencies {
            required("frozenlib")
            required("cloth-config")
            optional("biolith")
            optional("simple-copper-pipes")
            optional("trailier-tales")
            optional("glowtone")
            optional("the-copperier-age")
        }
    }
}
