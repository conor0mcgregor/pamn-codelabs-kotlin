pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "pamn-codelabs-kotlin"

include(":01-hola-mundo")
include(":02-happy-birthday")
include(":03-tarjeta-presentacion")
include(":04-lista-tareas")
include(":05-arquitectura")
