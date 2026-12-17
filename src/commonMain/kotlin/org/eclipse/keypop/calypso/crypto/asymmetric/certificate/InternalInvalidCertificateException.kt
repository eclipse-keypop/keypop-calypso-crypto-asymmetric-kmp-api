/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.calypso.crypto.asymmetric.certificate

import kotlin.jvm.JvmOverloads

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Internal Invalid
 * Certificate](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_InternalInvalidCertificate)
 *
 * @since 0.3.0
 */
public open class InternalInvalidCertificateException
@JvmOverloads
constructor(message: String, cause: Throwable? = null) : RuntimeException(message, cause)
