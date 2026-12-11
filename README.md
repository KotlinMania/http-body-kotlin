# http-body-kotlin in Kotlin

[![GitHub link](https://img.shields.io/badge/GitHub-KotlinMania%2Fhttp--body--kotlin-blue.svg)](https://github.com/KotlinMania/http-body-kotlin)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.kotlinmania/http-body-kotlin)](https://central.sonatype.com/artifact/io.github.kotlinmania/http-body-kotlin)
[![Build status](https://img.shields.io/github/actions/workflow/status/KotlinMania/http-body-kotlin/ci.yml?branch=main)](https://github.com/KotlinMania/http-body-kotlin/actions)

This is a Kotlin Multiplatform line-by-line transliteration port of [`hyperium/http-body`](https://github.com/hyperium/http-body).

**Original Project:** This port is based on [`hyperium/http-body`](https://github.com/hyperium/http-body). All design credit and project intent belong to the upstream authors; this repository is a faithful port to Kotlin Multiplatform with no behavioural changes intended.

### Porting status

This is an **in-progress port** at its first step. The Kotlin here is the unedited first pass of `rust-kotlin.kexe` over `http-body` `1.1.0`, whose source is in `tmp/http-body-1.1.0/`. It has not been built or tested. The goal is feature parity with the upstream Rust crate while providing a native Kotlin Multiplatform API. Where a Kotlin file carries a `// port-lint: source <path>` header, it names the upstream Rust file it was translated from, so the AST-distance tool can track provenance.

---

## Upstream README — `hyperium/http-body`

> The text below is reproduced and lightly edited from [`https://github.com/hyperium/http-body`](https://github.com/hyperium/http-body). It is the upstream project's own description and remains under the upstream authors' authorship; links have been rewritten to absolute upstream URLs so they continue to resolve from this repository.

## HTTP Body

A trait representing asynchronous operations on an HTTP body.

[![crates.io][crates-badge]][crates-url]
[![documentation][docs-badge]][docs-url]
[![MIT License][mit-badge]][mit-url]
[![CI Status][ci-badge]][ci-url]

[crates-badge]: https://img.shields.io/crates/v/http-body.svg
[crates-url]: https://crates.io/crates/http-body
[docs-badge]: https://docs.rs/http-body/badge.svg
[docs-url]: https://docs.rs/http-body
[mit-badge]: https://img.shields.io/badge/license-MIT-blue.svg
[mit-url]: https://github.com/hyperium/http-body/blob/HEAD/http-body/LICENSE
[ci-badge]: https://github.com/hyperium/http-body/workflows/CI/badge.svg
[ci-url]: https://github.com/hyperium/http-body/actions?query=workflow%3ACI

## License

This project is licensed under the [MIT license](https://github.com/hyperium/http-body/blob/HEAD/http-body/LICENSE).

### Contribution

Unless you explicitly state otherwise, any contribution intentionally submitted
for inclusion in `http-body` by you, shall be licensed as MIT, without any additional
terms or conditions.

---

## About this Kotlin port

### Installation

Not yet published to Maven Central. Once it is, the coordinates are:

```kotlin
dependencies {
    implementation("io.github.kotlinmania:http-body-kotlin:0.1.1")
}
```

The Kotlin package is `io.github.kotlinmania.httpbody`.

### Building

```bash
./gradlew build
./gradlew test
```

The build uses Kotlin `2.4.21` (`versions.kotlin` in `gradle.properties`). This port has not been built yet.

### Targets

The build configures the workspace's 17 targets:

- `jvm`
- `android`
- `js`
- `wasmJs`
- `wasmWasi`
- `macosArm64`
- `linuxX64`
- `linuxArm64`
- `mingwX64`
- `androidNativeArm64`
- `androidNativeX64`
- `iosArm64`
- `iosSimulatorArm64`
- `tvosArm64`
- `tvosSimulatorArm64`
- `watchosDeviceArm64`
- `watchosSimulatorArm64`

### Porting guidelines

See [AGENTS.md](AGENTS.md) for translator discipline, port-lint header convention, and Rust → Kotlin idiom mapping.

### License

This Kotlin port is distributed under the same `MIT` terms as the upstream [`hyperium/http-body`](https://github.com/hyperium/http-body). See [LICENSE](LICENSE) (and [NOTICE](NOTICE)) for the full text.

Original work copyrighted by the http-body authors.  
Kotlin port: Copyright (c) 2026 Sydney Renee and The Solace Project.

### Acknowledgments

Thanks to the [`hyperium/http-body`](https://github.com/hyperium/http-body) maintainers and contributors for the original Rust implementation. This port reproduces their work in Kotlin Multiplatform; bug reports about upstream design or behavior should go to the upstream repository.
