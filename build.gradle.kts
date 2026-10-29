plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("io.appium:java-client:10.0.0")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.35.0")
}


tasks.test {
    useJUnitPlatform()
}