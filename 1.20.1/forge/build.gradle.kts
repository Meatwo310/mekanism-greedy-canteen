import net.meatwo310.mdk.build.platformArtifacts
import net.meatwo310.mdk.build.req

plugins {
    id("lexforge-legacy-mod-conventions")
    id("lexforge-legacy-config-conventions")
}

val configuredVersion = project.property("configuredVersion").toString()
val mekanismVersion = project.property("mekanismVersion").toString()
val mixinExtrasVersion = project.property("mixinExtrasVersion").toString()
val appleskinVersion = project.property("appleskinVersion").toString()

// Mod Dependencies
dependencies {
    modImplementation("mekanism:Mekanism:$mekanismVersion")
    ciRuntimeMods("mekanism:Mekanism:$mekanismVersion")

    compileOnly("io.github.llamalad7:mixinextras-common:$mixinExtrasVersion")
    annotationProcessor("io.github.llamalad7:mixinextras-common:$mixinExtrasVersion")
    implementation("io.github.llamalad7:mixinextras-forge:$mixinExtrasVersion")
    jarJar("io.github.llamalad7:mixinextras-forge") {
        version {
            strictly("[$mixinExtrasVersion,)")
            prefer(mixinExtrasVersion)
        }
    }

    modRuntimeOnly(libs.configured, req(configuredVersion))
    modRuntimeOnly("curse.maven:appleskin-248787:$appleskinVersion")
}

platformArtifacts {
    publishingDependencies {
        required("mekanism")
    }
}
