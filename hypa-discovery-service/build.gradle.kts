plugins {
	kotlin("jvm") version "2.3.21"
	kotlin("plugin.spring") version "2.3.21"

	id("org.springframework.boot") version "4.1.0"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.hypa"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

extra["springCloudVersion"] = "2025.1.2"

dependencyManagement {
	imports {
		mavenBom(
			"org.springframework.cloud:spring-cloud-dependencies:${property("springCloudVersion")}"
		)
	}
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-web")

	implementation(
		"org.springframework.cloud:spring-cloud-starter-netflix-eureka-server"
	)

	implementation("org.jetbrains.kotlin:kotlin-reflect")

	implementation("tools.jackson.module:jackson-module-kotlin")

	developmentOnly(
		"org.springframework.boot:spring-boot-devtools"
	)

	testImplementation(
		"org.springframework.boot:spring-boot-starter-test"
	)
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll(
			"-Xjsr305=strict",
			"-Xannotation-default-target=param-property"
		)
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}