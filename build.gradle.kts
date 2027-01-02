import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
	id("net.fabricmc.fabric-loom")
	`maven-publish`
	id("org.jetbrains.kotlin.jvm") version "2.5.0"
}

version = "${providers.gradleProperty("version").get()}${providers.gradleProperty("commit").orNull.orEmpty()}"

repositories {
	maven {
		url = uri("https://api.modrinth.com/maven")
	}

	exclusiveContent {
		forRepository {
			maven {
				name = "GeckoLib"
				url = uri("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/")
			}
		}
		filter { includeGroupAndSubgroups("com.geckolib") }
	}
}

loom {
	splitEnvironmentSourceSets()

	mods {
		register("baking") {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.getByName("client"))
		}
	}
}

fabricApi {
	configureDataGeneration {
		client = true
		modId = "baking"
	}
}

dependencies {
	// To change the versions see the gradle.properties file
	minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
	implementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")

	// Fabric API. This is technically optional, but you probably want it anyway.
	implementation("net.fabricmc.fabric-api:fabric-api:${providers.gradleProperty("fabric_api_version").get()}")
    implementation("net.fabricmc:fabric-language-kotlin:${providers.gradleProperty("fabric_kotlin_version").get()}")

	// GeckoLib
	implementation("com.geckolib:geckolib-fabric-${property("minecraft_version")}:${property("geckolib_version")}")

	// Testing mods
	localRuntime("maven.modrinth:sodium:mc26.4-0.9.4-fabric")
	localRuntime("maven.modrinth:iris:1.12.5+26.4.1-fabric")
	localRuntime("maven.modrinth:rei:26.4.827+fabric")
	localRuntime("maven.modrinth:cloth-config:26.4.173+fabric")
	localRuntime("maven.modrinth:architectury-api:23.3.4+fabric")
	localRuntime("maven.modrinth:jade:26.4.3+fabric")
	localRuntime("maven.modrinth:modmenu:22.0.0-rc.1")
}

tasks.processResources {
	val version = version
	inputs.property("version", version)

	filesMatching("fabric.mod.json") {
		expand("version" to version)
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
}

tasks.withType<ProcessResources>().configureEach {
	this.duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

kotlin {
	compilerOptions {
		jvmTarget = JvmTarget.JVM_25
	}
}

java {
	// Loom will automatically attach sourcesJar to a RemapSourcesJar task and to the "build" task
	// if it is present.
	// If you remove this line, sources will not be generated.
	withSourcesJar()

	sourceCompatibility = JavaVersion.VERSION_25
	targetCompatibility = JavaVersion.VERSION_25
}

tasks.jar {
	val projectName = project.name
	inputs.property("projectName", projectName)

	from("LICENSE") {
		rename { "${it}_$projectName" }
	}
}

// configure the maven publication
publishing {
	publications {
		register<MavenPublication>("mavenJava") {
			from(components["java"])
		}
	}

	// See https://docs.gradle.org/current/userguide/publishing_maven.html for information on how to set up publishing.
	repositories {
		// Add repositories to publish to here.
		// Notice: This block does NOT have the same function as the block in the top level.
		// The repositories here will be used for publishing your artifact, not for
		// retrieving dependencies.
	}
}
