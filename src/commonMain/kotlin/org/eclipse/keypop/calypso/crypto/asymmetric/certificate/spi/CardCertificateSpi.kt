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
package org.eclipse.keypop.calypso.crypto.asymmetric.certificate.spi

import org.eclipse.keypop.calypso.crypto.asymmetric.InternalAsymmetricCryptoException
import org.eclipse.keypop.calypso.crypto.asymmetric.certificate.InternalInvalidCertificateException

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Card Certificate
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CardCertificateSpi)
 *
 * @since 0.3.0
 */
public interface CardCertificateSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3,
   * `issuerPublicKeyReference`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#prop_CardCertificateSpi_issuerPublicKeyReference)
   *
   * @since 0.3.0
   */
  public val issuerPublicKeyReference: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3,
   * `cardAid`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#prop_CardCertificateSpi_cardAid)
   *
   * @since 0.3.0
   */
  public val cardAid: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3,
   * `cardSerialNumber`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#prop_CardCertificateSpi_cardSerialNumber)
   *
   * @since 0.3.0
   */
  public val cardSerialNumber: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Check Certificate And Get
   * Public
   * Key](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateSpi_checkCertificateAndGetPublicKey)
   *
   * @throws InternalAsymmetricCryptoException
   * @throws InternalInvalidCertificateException
   * @since 0.3.0
   */
  @Throws(InternalAsymmetricCryptoException::class, InternalInvalidCertificateException::class)
  public fun checkCertificateAndGetPublicKey(
      issuerCertificateContent: CaCertificateContent
  ): ByteArray
}
