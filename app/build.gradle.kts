import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.serialization)
}

// Lee las credenciales de Supabase desde local.properties (archivo que no se sube a git).
val localProps = Properties().apply {
    rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) }
}

android {
    namespace = "ec.edu.uteq.apputeq"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "ec.edu.uteq.apputeq"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        // Las credenciales quedan disponibles en el código como BuildConfig.SUPABASE_URL / SUPABASE_KEY.
        buildConfigField("String", "SUPABASE_URL", "\"${localProps.getProperty("SUPABASE_URL", "")}\"")
        buildConfigField("String", "SUPABASE_KEY", "\"${localProps.getProperty("SUPABASE_KEY", "")}\"")
    }

    buildFeatures {
        viewBinding = true  // Acceso tipado a las vistas, sin findViewById en las pantallas.
        buildConfig = true  // Genera la clase BuildConfig con las credenciales.
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.fragment.ktx)

    // SDK de Supabase para Kotlin: el BOM fija la versión de todos sus módulos.
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.postgrest)
    implementation(libs.ktor.client.okhttp)

    // Carga de imágenes desde internet.
    implementation(libs.glide)
}
