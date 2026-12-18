import net.meatwo310.mdk.build.platformArtifacts

plugins {
    id("neoforge-mod-conventions")
    id("neoforge-config-conventions")
}

val mekanismVersion = project.property("mekanismVersion").toString()
val appleskinVersion = project.property("appleskinVersion").toString()

// Mod Dependencies
dependencies {
    implementation("mekanism:Mekanism:$mekanismVersion")
    ciRuntimeMods("mekanism:Mekanism:$mekanismVersion")

    // MixinExtras is bundled with NeoForge, so it is neither declared nor jar-in-jar'd here.

    "localRuntime"("maven.modrinth:appleskin:$appleskinVersion")
}

platformArtifacts {
    publishingDependencies {
        required("mekanism")
    }
}
