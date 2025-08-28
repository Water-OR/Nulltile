plugins {
    `java-library`
    `maven-publish`
}

group = "net.llvg"
version = property("lib_version") as String
base.archivesName = "Nulltile"

java {
    toolchain {
        version = JavaLanguageVersion.of(8)
    }
    
    withSourcesJar()
    withJavadocJar()
}

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("org.jetbrains:annotations:26.0.2")
    compileOnly("org.jspecify:jspecify:1.0.0")
}

tasks.withType<JavaCompile> {
    options.release = 8
}

publishing {
    repositories {
        mavenLocal()
    }
    
    publications {
        register<MavenPublication>("maven") {
            artifact(tasks["javadocJar"])
            artifact(tasks["sourcesJar"])
        }
    }
}