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
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, PCA Certificate
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_PcaCertificateSpi)
 *
 * @since 0.3.0
 */
public interface PcaCertificateSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Check Certificate And Get
   * Content](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_PcaCertificateSpi_checkCertificateAndGetContent)
   *
   * @throws AsymmetricCryptoException
   * @throws CertificateValidationException
   * @since 0.3.0
   */
  @Throws(AsymmetricCryptoException::class, CertificateValidationException::class)
  public fun checkCertificateAndGetContent(): CaCertificateContent
}
