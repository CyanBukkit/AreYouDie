dependencies {
    implementation("com.sparkjava:spark-core:2.9.4")
    implementation("org.yaml:snakeyaml:2.2")
    // Logging is usually provided by the platform, but common might need an abstraction.
    // SparkJava uses SLF4J.
    implementation("org.slf4j:slf4j-simple:1.7.36") // Ensure we have a logger implementation for standalone testing or if needed
}
