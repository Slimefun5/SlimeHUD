plugins {
    java
    id("com.gradleup.shadow") version "9.3.2"
    id("io.github.intisy.github-gradle") version "1.8.3"
}

group = "io.github.schntgaispock"
description = "SlimeHUD is a Slimefun addon that shows what a placed Slimefun block is and what it is doing."

repositories {
    maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
}

apply(from = "https://raw.githubusercontent.com/Slimefun5/gradle/main/slimefun-addon.gradle")

dependencies {
    githubImplementation("Slimefun5:InfinityLib:v1.3.14.9")
    implementation("org.bstats:bstats-bukkit:3.0.2")
    compileOnly("me.clip:placeholderapi:2.11.6")
}

tasks {
    shadowJar {
        relocate("io.github.mooy1.infinitylib", "io.github.schntgaispock.slimehud.infinitylib")
        relocate("org.bstats", "io.github.schntgaispock.slimehud.libs.bstats")
        exclude("io/github/thebusybiscuit/slimefun5/**")
    }
}
