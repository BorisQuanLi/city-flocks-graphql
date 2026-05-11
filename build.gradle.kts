plugins {
    kotlin("jvm") version "2.0.0"
    id("com.github.johnrengelman.shadow") version "8.1.1"
    application
}

group = "com.cityflocks"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-server-core-jvm:2.3.11")
    implementation("io.ktor:ktor-server-netty-jvm:2.3.11")
    implementation("io.ktor:ktor-server-content-negotiation-jvm:2.3.11")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:2.3.11")
    implementation("io.ktor:ktor-server-call-logging-jvm:2.3.11")
    
    // GraphQL
    implementation("com.expediagroup:graphql-kotlin-ktor-server:7.1.1")
    
    // Firestore
    implementation("com.google.firebase:firebase-admin:9.3.0")
    
    // Pub/Sub
    implementation("com.google.cloud:google-cloud-pubsub:1.129.1")

    implementation("org.slf4j:slf4j-simple:2.0.9")

    testImplementation(kotlin("test"))
}

application {
    mainClass.set("com.cityflocks.ApplicationKt")
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    kotlinOptions {
        jvmTarget = "21"
    }
}

tasks.register("buildFatJar") {
    dependsOn("shadowJar")
}
