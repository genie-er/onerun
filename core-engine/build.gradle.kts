dependencies {
    // JSON-сериализация (конфиги монстров/предметов и сохранения)
    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.2")

    // Логирование
    implementation("org.slf4j:slf4j-api:2.0.16")
    runtimeOnly("ch.qos.logback:logback-classic:1.5.12")

    // Тестирование (JUnit 5 + AssertJ)
    testImplementation(platform("org.junit:junit-bom:5.11.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.assertj:assertj-core:3.26.3")
}