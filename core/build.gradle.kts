tasks {
    processResources {
        filesMatching("plugin.yml") {
            expand(rootProject.properties)
        }
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    }
}
dependencies {
    compileOnly("cn.nukkit:nukkit:1.0-SNAPSHOT")
}