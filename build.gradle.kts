plugins {
    application
    id("java")
    id("com.github.ben-manes.versions") version "0.52.0"
    checkstyle
    jacoco
}

group = "io.github.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

checkstyle {
    toolVersion = "11.0.0"
}

dependencies {
    implementation("com.h2database:h2:2.2.220")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

application {
    mainClass = "io.hexlet.Application"
}

tasks.test {
    useJUnitPlatform()
}
