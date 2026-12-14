package com.yausername.youtubedl_android

import org.gradle.api.Project
import org.gradle.api.publish.PublishingExtension
import org.gradle.kotlin.dsl.get
import org.gradle.kotlin.dsl.getByType
import org.gradle.plugins.signing.SigningExtension

internal fun Project.configureSigning() {
    val publishing = extensions.getByType<PublishingExtension>()

    extensions.getByType<SigningExtension>().run {
        val key = System.getenv("SIGNING_KEY")
        if (!key.isNullOrBlank()) {
            useInMemoryPgpKeys(key, System.getenv("SIGNING_PASSWORD"))
            sign(publishing.publications["release"])
        }
    }
}
