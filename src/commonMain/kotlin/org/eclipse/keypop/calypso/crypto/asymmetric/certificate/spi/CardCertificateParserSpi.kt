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

import org.eclipse.keypop.calypso.crypto.asymmetric.certificate.InternalInvalidCertificateException

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Card Certificate Parser
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CardCertificateParserSpi)
 *
 * @since 0.3.0
 */
public interface CardCertificateParserSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3,
   * `certificateType`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#prop_CardCertificateParserSpi_certificateType)
   *
   * @since 0.3.0
   */
  public val certificateType: Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Parse
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_CardCertificateParserSpi_parseCertificate)
   *
   * @throws InternalInvalidCertificateException
   * @since 0.3.0
   */
  @Throws(InternalInvalidCertificateException::class)
  public fun parseCertificate(cardOutputData: ByteArray): CardCertificateSpi
}
