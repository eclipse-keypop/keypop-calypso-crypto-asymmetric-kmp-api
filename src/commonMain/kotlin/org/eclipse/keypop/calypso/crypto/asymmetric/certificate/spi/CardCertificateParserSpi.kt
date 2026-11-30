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

import org.eclipse.keypop.calypso.crypto.asymmetric.certificate.CertificateValidationException

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Card Certificate Parser
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CardCertificateParserSpi)
 *
 * @since 0.3.0
 */
public interface CardCertificateParserSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Get Certificate
   * Type](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateParserSpi_getCertificateType)
   *
   * @since 0.3.0
   */
  public fun getCertificateType(): Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Parse
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateParserSpi_parseCertificate)
   *
   * @throws CertificateValidationException
   * @since 0.3.0
   */
  @Throws(CertificateValidationException::class)
  public fun parseCertificate(cardOutputData: ByteArray): CardCertificateSpi
}
