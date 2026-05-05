plugins {
    // Declare plugins at root level without applying them
    // This allows version management while avoiding class loader conflicts
    // See: https://github.com/google/dagger/issues/3965
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt.android) apply false
}
