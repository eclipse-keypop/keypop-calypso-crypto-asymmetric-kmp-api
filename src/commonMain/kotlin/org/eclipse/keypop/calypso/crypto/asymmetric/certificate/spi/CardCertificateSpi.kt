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

import org.eclipse.keypop.calypso.crypto.asymmetric.AsymmetricCryptoException
import org.eclipse.keypop.calypso.crypto.asymmetric.certificate.CertificateValidationException

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Card Certificate
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CardCertificateSpi)
 *
 * @since 0.3.0
 */
public interface CardCertificateSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Get Issuer Public Key
   * Reference](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateSpi_getIssuerPublicKeyReference)
   *
   * @since 0.3.0
   */
  public fun getIssuerPublicKeyReference(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Get Card
   * AID](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateSpi_getCardAid)
   *
   * @since 0.3.0
   */
  public fun getCardAid(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Get Card Serial
   * Number](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateSpi_getCardSerialNumber)
   *
   * @since 0.3.0
   */
  public fun getCardSerialNumber(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Check Certificate And Get
   * Public
   * Key](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateSpi_checkCertificateAndGetPublicKey)
   *
   * @throws AsymmetricCryptoException
   * @throws CertificateValidationException
   * @since 0.3.0
   */
  @Throws(AsymmetricCryptoException::class, CertificateValidationException::class)
  public fun checkCertificateAndGetPublicKey(
      issuerCertificateContent: CaCertificateContent
  ): ByteArray
}
