plugins { id("com.android.application") version "9.5.3" apply false }
val ostostaskuBuildRoot = providers.gradleProperty("ostostasku.buildRoot").getOrElse("D:/Build/OstosTasku")

allprojects { layout.buildDirectory.set(file("$ostostaskuBuildRoot/current/" + if (path == ":") "root" else path.trim(':'))) }

