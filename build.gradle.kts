plugins {
	java
	id("com.google.protobuf") version "0.9.4"
}

group = "k.buglak"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("io.grpc:grpc-core:1.64.1")
	implementation("io.grpc:grpc-protobuf:1.64.1")
	implementation("io.grpc:grpc-stub:1.64.1")
	implementation("com.google.protobuf:protobuf-java:4.28.2")
	implementation("javax.annotation:javax.annotation-api:1.3.2")
	runtimeOnly("io.grpc:grpc-netty-shaded:1.64.1")
}

protobuf {
	protoc {
		artifact = "com.google.protobuf:protoc:4.28.2"
	}
	plugins {
		create("grpc") {
			artifact = "io.grpc:protoc-gen-grpc-java:1.64.1"
		}
	}
	generateProtoTasks {
		all().forEach { task ->
			task.plugins {
				create("grpc")
			}
		}
	}
}
