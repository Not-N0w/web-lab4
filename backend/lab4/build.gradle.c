plugins {
    id 'java'
}

group = 'com.github.not.n0w'
version = '1.0-SNAPSHOT'


repositories {
    mavenCentral()
}

dependencies {
    compileOnly("javax.servlet:javax.servlet-api:4.0.1")
    implementation("org.springframework:spring-webmvc:5.3.30")
    implementation("org.springframework:spring-context:5.3.30")
    implementation("org.springframework:spring-beans:5.3.30")
    implementation("org.springframework.security:spring-security-config:5.8.11")
    implementation("org.springframework.security:spring-security-web:5.8.11")
    implementation("org.springframework.security:spring-security-oauth2-resource-server:5.8.11")
    implementation("org.springframework.security:spring-security-oauth2-jose:5.8.11")
    implementation("org.springframework.security:spring-security-oauth2-client:5.8.11")
    implementation("org.springframework.data:spring-data-jpa:2.7.0")
    implementation("org.springframework.data:spring-data-commons:2.7.0")
    implementation("javax.persistence:javax.persistence-api:2.2")
    implementation("org.hibernate:hibernate-core:5.6.0.Final")
    implementation 'org.mapstruct:mapstruct:1.5.5.Final'
    annotationProcessor 'org.mapstruct:mapstruct-processor:1.5.5.Final'
    compileOnly("org.projectlombok:lombok:1.18.42")
    annotationProcessor("org.projectlombok:lombok:1.18.42")
    implementation "org.springframework:spring-websocket:5.3.30"
    implementation "org.springframework:spring-context-support:5.3.30"
    implementation "org.springframework:spring-messaging:5.3.30"

    testImplementation 'org.junit.jupiter:junit-jupiter:5.10.2'
    testImplementation 'org.junit.jupiter:junit-jupiter-params:5.10.2'
    testImplementation 'org.mockito:mockito-core:5.11.0'
    testImplementation 'org.mockito:mockito-junit-jupiter:5.11.0'
    testImplementation("io.rest-assured:spring-mock-mvc:3.0.0")
    testImplementation 'org.springframework:spring-test:5.3.30'
    testImplementation 'org.springframework:spring-webmvc:5.3.30'
    testImplementation 'javax.servlet:javax.servlet-api:4.0.1'
    testImplementation 'com.fasterxml.jackson.core:jackson-databind:2.15.2'
    testImplementation 'com.jayway.jsonpath:json-path:2.8.0'
    implementation("org.seleniumhq.selenium:selenium-java:4.43.0")
}



tasks.register('compile', JavaCompile) {
    group = 'lab3'
    dependsOn 'classes'
}

tasks.named('build') {
    group = 'lab3'

    dependsOn 'compile'
    dependsOn 'jar'
}

tasks.named('clean') {
    group = 'lab3'

    doLast {
        exec {
            commandLine 'rm', '-rf', "$buildDir"
        }
    }
}

tasks.named('test', Test) {
    useJUnitPlatform()
    exclude '**/selenium/**'

    testLogging {
        events 'passed', 'failed', 'skipped'
    }
}

tasks.register('selenium-test', Test) {
    group 'lab3'

    useJUnitPlatform()
    testClassesDirs = sourceSets.test.output.classesDirs
    classpath = sourceSets.test.runtimeClasspath

    include '**/selenium/**'

    testLogging {
        events 'passed', 'failed', 'skipped'
    }
}

ext.dependenciesPath = "$projectDir/libs"

tasks.register("compy-deps", Copy) {
    group = 'lab3'

    into("${dependenciesPath}")

    into('runtime') {
        from configurations.runtimeClasspath
    }
    into('compile-only') {
        from configurations.compileClasspath
    }
    into('processors') {
        from configurations.annotationProcessor
    }
}
