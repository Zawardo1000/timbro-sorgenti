/*
 * Lock delle librerie (dal 14/12/2026, revisione di sicurezza): gradle.lockfile in ogni modulo e
 * buildscript-gradle.lockfile qui hanno la versione esatta di tutte le librerie, anche di quelle che le nostre si
 * portano dietro, e dei plugin di costruzione. La build usa quelle e nessun'altra; il server le controlla ogni notte
 * su OSV (immagini-controllo). Per cambiare una versione: libs.versions.toml, poi i lock si riscrivono (CLAUDE.md).
 */
buildscript {
    configurations.classpath { resolutionStrategy.activateDependencyLocking() }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.ksp) apply false
}

allprojects {
    dependencyLocking { lockAllConfigurations() }
}
