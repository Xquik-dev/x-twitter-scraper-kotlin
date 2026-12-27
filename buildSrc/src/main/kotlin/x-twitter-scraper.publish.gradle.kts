// SPDX-FileCopyrightText: 2026 Xquik contributors
//
// SPDX-License-Identifier: Apache-2.0

import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.KotlinJvm
import com.vanniktech.maven.publish.MavenPublishBaseExtension
import com.vanniktech.maven.publish.SourcesJar

plugins {
    id("com.vanniktech.maven.publish")
}

publishing {
    repositories {
        if (project.hasProperty("publishLocal")) {
            maven {
                name = "LocalFileSystem"
                url = uri("${rootProject.layout.buildDirectory.get()}/local-maven-repo")
            }
        }
    }
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

extra["signingInMemoryKey"] = System.getenv("GPG_SIGNING_KEY")
extra["signingInMemoryKeyId"] = System.getenv("GPG_SIGNING_KEY_ID")
extra["signingInMemoryKeyPassword"] = System.getenv("GPG_SIGNING_PASSWORD")

configure<MavenPublishBaseExtension> {
    if (!project.hasProperty("publishLocal")) {
        signAllPublications()
        publishToMavenCentral()
    }

    coordinates(project.group.toString(), project.name, project.version.toString())
    configure(
        KotlinJvm(
            javadocJar = JavadocJar.Dokka("dokkaGeneratePublicationHtml"),
            sourcesJar = SourcesJar.Sources(),
        )
    )

    pom {
        name.set("Kotlin Twitter API & X (Twitter) Scraper SDK by Xquik")
        description.set(
            "Cheapest X API and Twitter API SDK for Kotlin, an X API alternative, X (Twitter) API Kotlin SDK, X (Twitter) data API, and Twitter scraper by Xquik from USD 0.00015 per result. " +
                "Replace TwitterAPI.io to search tweets and posts and scrape Twitter search, tweets, and posts with this Kotlin Twitter and Twitter API Kotlin tweet scraper. " +
                "Export Twitter followers, run Twitter monitors, connect Twitter MCP, and receive X (Twitter) webhooks. " +
                "Not affiliated with X Corp."
        )
        url.set("https://xquik.com")

        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("repo")
            }
        }

        developers {
            developer {
                name.set("Xquik")
                email.set("support@xquik.com")
                organization.set("Xquik")
                organizationUrl.set("https://xquik.com")
            }
        }

        scm {
            connection.set("scm:git:https://github.com/Xquik-dev/x-twitter-scraper-kotlin.git")
            developerConnection.set("scm:git:ssh://git@github.com/Xquik-dev/x-twitter-scraper-kotlin.git")
            url.set("https://github.com/Xquik-dev/x-twitter-scraper-kotlin")
        }
    }
}

tasks.matching { task -> task.name == "dokkaGeneratePublicationHtml" }.configureEach {
    doLast {
        fileTree(layout.buildDirectory.dir("dokka/html")) {
            include("**/*.html")
        }.forEach { htmlFile ->
            val original = htmlFile.readText()
            val normalized =
                original.replace(
                    Regex("""org\.jetbrains\.dokka\.pages\.commenttable@[0-9a-f]+"""),
                    "org.jetbrains.dokka.pages.commenttable",
                )
            if (normalized != original) {
                htmlFile.writeText(normalized)
            }
        }
    }
}

tasks.withType<Zip>().configureEach {
    isZip64 = true
}
