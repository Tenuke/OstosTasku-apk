plugins { id("com.android.application") }
android {
    namespace = "fi.ostostasku"
    compileSdk { version = release(37) { minorApiLevel = 1 } }
    buildToolsVersion = "37.0.0"
    defaultConfig { applicationId = "fi.ostostasku"; minSdk = 26; targetSdk = 37; versionCode = 4; versionName = "1.0" }
    buildFeatures { buildConfig = true }
    testOptions.unitTests.isIncludeAndroidResources = true
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    signingConfigs.getByName("debug") { storeFile = file(providers.gradleProperty("ostostasku.keystore").getOrElse("D:/DevTools/OstosTasku/development.keystore")) }
    testOptions.unitTests.all {
        it.doFirst { file(it.systemProperties["java.io.tmpdir"].toString()).mkdirs() }
        it.systemProperty("robolectric.dependency.repo.url", "https://repo.maven.apache.org/maven2")
        it.systemProperty("java.io.tmpdir", "${providers.gradleProperty("ostostasku.buildRoot").getOrElse("D:/Build/OstosTasku")}/test-tmp")
        it.systemProperty("maven.repo.local", "${providers.gradleProperty("ostostasku.buildRoot").getOrElse("D:/Build/OstosTasku")}/robolectric-maven")
    }
}
dependencies { testImplementation("junit:junit:4.13.2"); testImplementation("org.robolectric:robolectric:4.16") }


