plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.koin.compiler)
}

kotlin { jvmToolchain(17) }

dependencies {
    api(project(":domain:tracking:model"))
    implementation(platform(libs.koin.bom))
    implementation(libs.koin.core)
    implementation(libs.koin.annotations)
    testImplementation(kotlin("test"))
}
