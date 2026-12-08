plugins {
    application
    id("com.gradleup.shadow") version "8.3.5"
}

val gdxVersion = "1.13.0"

dependencies {
    implementation(project(":core-engine"))

    // LibGDX Core & LWJGL3 Desktop Backend (Apache 2.0 License)
    implementation("com.badlogicgames.gdx:gdx:$gdxVersion")
    implementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:$gdxVersion")
    runtimeOnly("com.badlogicgames.gdx:gdx-platform:$gdxVersion:natives-desktop")
}

application {
    mainClass.set("io.github.genieer.onerun.client.DesktopLauncher")
}

// Настройка для macOS (если будете запускать на Mac)
tasks.named<JavaExec>("run") {
    if (System.getProperty("os.name").lowercase().contains("mac")) {
        jvmArgs("-XstartOnFirstThread")
    }
}