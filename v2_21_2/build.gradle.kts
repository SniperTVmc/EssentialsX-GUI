plugins {
    id("java-library")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

repositories {

    // Paper API
    maven {
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }

    // EssentialsX
    maven {
        url = uri("https://repo.essentialsx.net/snapshots/")
    }
}

dependencies {
    implementation(project(":base"))

    compileOnly("io.papermc.paper:paper-api:26.3.build.+")
    compileOnly("net.essentialsx:EssentialsX:2.21.2-SNAPSHOT") {
        exclude(group = "io.papermc.paper", module = "paper-api")
    }
}
