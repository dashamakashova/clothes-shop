plugins {
    id("java")
    war
    id("org.gretty") version "4.1.5"
}

group = "ru.dvmakashova"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.postgresql:postgresql:42.7.7")
    implementation("com.zaxxer:HikariCP:5.1.0")
    implementation("org.flywaydb:flyway-core:9.22.3")
    // Эти API предоставляет Tomcat, поэтому их не нужно включать в WAR.
    providedCompile("jakarta.servlet:jakarta.servlet-api:6.0.0")
    providedCompile("jakarta.el:jakarta.el-api:5.0.0")
    implementation("jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api:3.0.0")
    implementation("org.glassfish.web:jakarta.servlet.jsp.jstl:3.0.1")
    // заглушка логирования
    runtimeOnly("org.slf4j:slf4j-nop:2.0.13")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

gretty {
    servletContainer = "tomcat10"
    contextPath = "/clothes-shop"
    httpPort = 8080
}

tasks.war {
    archiveFileName.set("clothes-shop.war")
}

// Консольная версия из второй лабораторной остаётся доступной.
tasks.register<JavaExec>("consoleRun") {
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("ru.dvmakashova.Main")
    standardInput = System.`in`
    jvmArgs("-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8")
}
