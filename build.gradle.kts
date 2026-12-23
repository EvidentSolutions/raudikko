import com.vanniktech.maven.publish.SonatypeHost

plugins {
    `java-library`
    id("com.vanniktech.maven.publish") version "0.32.0"
}

group = "fi.evident.raudikko"
version = "0.1.4"

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("org.jetbrains:annotations:20.1.0")

    testCompileOnly("org.jetbrains:annotations:20.1.0")
    testImplementation("org.puimula.voikko:libvoikko:4.1.1")
    testImplementation("net.java.dev.jna:jna:5.14.0")
    testImplementation(platform("org.junit:junit-bom:5.7.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

tasks.javadoc {
    // Silence doclint's warnings about missing @param and @return tags
    (options as CoreJavadocOptions).addStringOption("Xdoclint:-missing", "-quiet")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Javadoc> {
    options.encoding = "UTF-8"
}

tasks.test {
    useJUnitPlatform()
}

mavenPublishing {
    publishToMavenCentral(SonatypeHost.CENTRAL_PORTAL)
    signAllPublications()

    coordinates(
        groupId = "fi.evident.raudikko",
        artifactId = "raudikko",
        version = project.findProperty("projectVersion") as String? ?: project.version.toString()
    )

    pom {
        name.set("Raudikko")
        description.set("Morphological analysis for Finnish")
        url.set("https://github.com/EvidentSolutions/raudikko")

        licenses {
            license {
                name.set("GNU General Public License, version 3")
                url.set("https://opensource.org/licenses/GPL-3.0")
            }
        }

        developers {
            developer {
                id.set("komu")
                name.set("Juha Komulainen")
            }
        }

        scm {
            connection.set("scm:git:git@github.com:EvidentSolutions/raudikko.git")
            developerConnection.set("scm:git:git@github.com:EvidentSolutions/raudikko.git")
            url.set("https://github.com/EvidentSolutions/raudikko")
        }
    }
}
