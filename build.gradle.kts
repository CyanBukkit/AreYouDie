plugins {
    kotlin("jvm") version "1.9.20"
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

allprojects {
    group = "cn.cyanbukkit.areyoudie"
    version = "1.0.0"

    repositories {
        mavenLocal()
        maven("https://nexus.cyanbukkit.cn/repository/maven-public/")
        maven("https://maven.elmakers.com/repository")
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "org.jetbrains.kotlin.jvm")

    java {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(17))
        }
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
    }
    
    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        kotlinOptions.jvmTarget = "17"
    }

    dependencies {
        compileOnly("org.projectlombok:lombok:1.18.30")
        annotationProcessor("org.projectlombok:lombok:1.18.30")
    }
}

// 根项目的 shadowJar 配置，用于聚合所有模块（虽然通常是在 specific module 或者做一个 distribution module，
// 但根据 rules3.yaml 的 "Single JAR" 要求，我们需要把所有东西打包在一起。
// 不过通常做法是，common 被其他模块引用，然后分别打包，或者做一个 all-in-one jar。
// 既然 rules 说 "单个JAR必须能在Velocity/Spigot/Bungee任意环境加载"，意味着我们需要一个 Fat Jar 包含所有平台的 Main class。
// 我们可以在根目录或者单独创建一个 distribution 模块来做这件事。
// 但根据 rules3.yaml 第 179 行 "使用shadowJar插件打包所有依赖"，以及 "AreYouDie-版本.jar"，
// 看起来是希望根项目产出一个包，或者某个主模块产出。
// 考虑到结构，我们可以让根项目的 shadowJar 任务聚合所有子项目的输出。
// 或者，更简单的方法是：让每个子模块都依赖 common，然后我们构建的时候，其实是构建一个包含了所有 Platform Main Class 的 Jar。
// 最好的方式是：让根项目或者一个特殊的模块（比如 'plugin'）依赖 velocity, spigot, bungee，然后打包。
// 但这里为了简化，且符合 "单个JAR" 的要求，我们可以配置根项目的 shadowJar 来包含所有子项目的 sourceSet output。

// 但标准做法通常是：
// common 模块
// platform-velocity 模块 (depends on common)
// platform-spigot 模块 (depends on common)
// platform-bungee 模块 (depends on common)
// 然后打一个包包含这三个模块的所有类。

// 让我们尝试在根 build.gradle.kts 中配置 shadowJar 来合并所有子项目。

tasks.shadowJar {
    archiveBaseName.set("AreYouDie")
    archiveClassifier.set("")
    // mergeServiceFiles() // Required for SPI if any
    relocate("spark", "cn.cyanbukkit.areyoudie.libs.spark")
    relocate("javax.servlet", "cn.cyanbukkit.areyoudie.libs.javax.servlet")
    relocate("org.eclipse.jetty", "cn.cyanbukkit.areyoudie.libs.jetty")
    relocate("org.slf4j", "cn.cyanbukkit.areyoudie.libs.slf4j") 
    // Note: Relocating slf4j might be risky if we interact with platform slf4j, 
    // but since common uses JUL and Spark uses SLF4J, we want to shade Spark's usage.
}

dependencies {
    // 根项目依赖所有子项目以进行聚合打包
    implementation(project(":common"))
    implementation(project(":velocity"))
    implementation(project(":spigot"))
    implementation(project(":bungee"))
}
