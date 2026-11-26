buildscript {
    repositories {
        mavenCentral()
    }

    dependencies {
        classpath("org.flywaydb:flyway-database-postgresql:11.14.0")

        classpath("org.postgresql:postgresql:42.7.4")
    }
}

plugins {
    kotlin("jvm") version "2.3.21"

    kotlin("plugin.spring") version "2.3.21"

    id("org.springframework.boot") version "4.1.2"

    id("io.spring.dependency-management") version "1.1.7"

    kotlin("plugin.jpa") version "2.3.21"

    id("org.flywaydb.flyway") version "11.14.0"
}

group = "com.hzokbe"

version = "0.0.1-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation("org.springframework.boot:spring-boot-starter-flyway")

    implementation("org.springframework.boot:spring-boot-starter-security")

    implementation("org.springframework.boot:spring-boot-starter-validation")

    implementation("org.springframework.boot:spring-boot-starter-webmvc")

    implementation("org.flywaydb:flyway-database-postgresql")

    implementation("org.jetbrains.kotlin:kotlin-reflect")

    implementation("tools.jackson.module:jackson-module-kotlin")

    implementation("io.jsonwebtoken:jjwt-api:0.13.0")

    runtimeOnly("org.postgresql:postgresql")

    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.13.0")

    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.13.0")

    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")

    testImplementation("org.springframework.boot:spring-boot-starter-flyway-test")

    testImplementation("org.springframework.boot:spring-boot-starter-security-test")

    testImplementation("org.springframework.boot:spring-boot-starter-validation-test")

    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")

    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

allOpen {
    annotation("jakarta.persistence.Entity")

    annotation("jakarta.persistence.MappedSuperclass")

    annotation("jakarta.persistence.Embeddable")
}

tasks.withType<Test> {
    useJUnitPlatform()
}

flyway {
    url = "jdbc:postgresql://localhost:5432/miru"
    user = "miru"
    password = "miru"
}
