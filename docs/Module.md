# Module Keypop Calypso Crypto Asymmetric KMP API

Kotlin Multiplatform transcription of the **Terminal Calypso Crypto Asymmetric API** specification proposed by
the [Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/)
open-source project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API is the contract through which the Calypso card extension delegates its public-key cryptography: the
PKI session with the card, and the parsing and validation of the certificate chain that authenticates it. It
declares no behaviour and carries no platform-specific code -- everything lives in the common source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#sec_class_diagram) gives
the overall picture; the signatures below give the Kotlin one.

## Reading this documentation

Each type and each operation carries a link to its **normative definition** in the specification, and nothing
more. The descriptions are deliberately not duplicated here: the specification is the reference, and a copy
would age silently as the specification is corrected.

Those links target the `latest-0.3` alias of the published specification, which always resolves to the latest
patch of that minor version: this library and the specification share their major and minor version, each
advancing its own patch level.

- [Specification of the Terminal Calypso Crypto Asymmetric API](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

Four packages, following the logical namespaces of the specification: `calypso.crypto.asymmetric` holds the
constants and the cryptographic error, `calypso.crypto.asymmetric.certificate` the validation error,
`calypso.crypto.asymmetric.certificate.spi` the certificates, their parsers and the content a validated CA
certificate exposes, and `calypso.crypto.asymmetric.transaction.spi` the manager that runs the PKI session.

Public keys cross this API as byte arrays, never as native key handles: the content of a CA certificate
carries an X.509 `SubjectPublicKeyInfo` in DER, while the card public key is the raw value read from the card.

## Platforms

Published for the **JVM** -- which also serves Android, the artifact being a Java 8 jar -- and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
