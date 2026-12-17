plugins { alias(libs.plugins.kotlin.jvm) }

kotlin { jvmToolchain(17) }

dependencies {
    api(project(":domain:albums:model"))
    implementation(libs.kotlinx.coroutines.core)
    testImplementation(kotlin("test"))
}
