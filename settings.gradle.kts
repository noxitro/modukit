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

// CodeQL は、コンパイラが動くところを見て解析する。コンパイルの結果がビルドキャッシュから復元されると、
// 解析するコードが無くなって失敗するので、CodeQL のビルドではローカルのビルドキャッシュを使わない
// (CodeQL の既定の設定は、Gradle のキャッシュを前の回から復元する)。
if (providers.environmentVariablesPrefixedBy("CODEQL_").get().isNotEmpty()) {
    buildCache {
        local {
            isEnabled = false
        }
    }
}

rootProject.name = "modukit"

include(":apps:wake-update")
include(":apps:wake-update:sleeper")
