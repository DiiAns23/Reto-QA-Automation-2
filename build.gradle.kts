plugins {
    java
    id("net.serenity-bdd.serenity-gradle-plugin") version "4.0.12"
}

group = "com.saucedemo.automation"
version = "1.0.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

val serenityVersion = "4.0.12"
val cucumberVersion = "7.15.0"
val junitVersion = "4.13.2"

dependencies {
    // Serenity BDD Core
    testImplementation("net.serenity-bdd:serenity-core:$serenityVersion")

    // Serenity + Cucumber integration
    testImplementation("net.serenity-bdd:serenity-cucumber:$serenityVersion")

    // Screenplay Pattern
    testImplementation("net.serenity-bdd:serenity-screenplay:$serenityVersion")
    testImplementation("net.serenity-bdd:serenity-screenplay-webdriver:$serenityVersion")
    testImplementation("net.serenity-bdd:serenity-ensure:$serenityVersion")

    // Cucumber with JUnit 4 (Serenity works better with JUnit 4)
    testImplementation("io.cucumber:cucumber-java:$cucumberVersion")
    testImplementation("io.cucumber:cucumber-junit:$cucumberVersion")

    // JUnit 4 (for Serenity runner)
    testImplementation("junit:junit:$junitVersion")

    // Selenium WebDriver
    testImplementation("org.seleniumhq.selenium:selenium-java:4.16.1")

    // WebDriverManager (manages ChromeDriver automatically)
    testImplementation("io.github.bonigarcia:webdrivermanager:5.6.2")

    // Logging
    testImplementation("org.slf4j:slf4j-simple:2.0.9")

    // AssertJ for better assertions (optional)
    testImplementation("org.assertj:assertj-core:3.24.2")
}

tasks.test {
    // Use JUnit 4 for Serenity
    useJUnit()

    // WebDriver configuration
    systemProperty("webdriver.driver", "chrome")
    systemProperty("webdriver.autodownload", "true")

    // Cucumber configuration
    systemProperty("cucumber.publish.quiet", "true")

    // Serenity configuration
    systemProperty("serenity.take.screenshots", "AFTER_EACH_STEP")
    systemProperty("serenity.report.show.step.details", "true")

    // Test logging
    testLogging {
        events("passed", "skipped", "failed", "standard_out", "standard_error")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }

    // Memory configuration
    minHeapSize = "512m"
    maxHeapSize = "2048m"

    // Continue on failures
    ignoreFailures = false

    // Generate Serenity reports
    finalizedBy("aggregate")
}

// Configure the existing 'aggregate' task
tasks.named("aggregate") {
    doLast {
        println("======================================")
        println("✅ Serenity reports generated!")
        println("📊 Open: target/site/serenity/index.html")
        println("======================================")
    }
}

// Serenity plugin configuration
serenity {
    reports = listOf("single-page-html", "json")
}

// Clean previous reports
tasks.clean {
    delete("target")
    delete("build")
}

// Custom task for verbose test output
tasks.register<Test>("testVerbose") {
    group = "verification"
    description = "Run tests with verbose output"

    useJUnit()

    testLogging {
        events("passed", "skipped", "failed", "standard_out", "standard_error")
        showStandardStreams = true
        showExceptions = true
        showCauses = true
        showStackTraces = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }

    finalizedBy("aggregate")
}

// Encoding configuration
tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

// Task to show environment information
tasks.register("showEnvironment") {
    group = "help"
    description = "Shows environment and dependency information"
    doLast {
        println("📦 Project Information:")
        println("  - Project: ${project.name}")
        println("  - Version: ${project.version}")
        println("  - Java: ${JavaVersion.current()}")
        println("")
        println("📚 Dependency Versions:")
        println("  - Serenity BDD: $serenityVersion")
        println("  - Cucumber: $cucumberVersion")
        println("  - JUnit 4: $junitVersion")
        println("")
        println("🎯 To run tests:")
        println("  ./gradlew clean test")
        println("")
        println("📊 To view reports:")
        println("  target/site/serenity/index.html")
    }
}