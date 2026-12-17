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
package org.eclipse.keypop.calypso.crypto.asymmetric.transaction.spi

import org.eclipse.keypop.calypso.crypto.asymmetric.InternalAsymmetricCryptoException

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Asymmetric Crypto Card
 * Transaction Manager
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_AsymmetricCryptoCardTransactionManagerSpi)
 *
 * @since 0.3.0
 */
public interface AsymmetricCryptoCardTransactionManagerSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Init Terminal PKI
   * Session](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_AsymmetricCryptoCardTransactionManagerSpi_initTerminalPkiSession)
   *
   * @throws InternalAsymmetricCryptoException
   * @since 0.3.0
   */
  @Throws(InternalAsymmetricCryptoException::class)
  public fun initTerminalPkiSession(cardPublicKey: ByteArray)

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Update Terminal PKI
   * Session](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_AsymmetricCryptoCardTransactionManagerSpi_updateTerminalPkiSession)
   *
   * @throws InternalAsymmetricCryptoException
   * @since 0.3.0
   */
  @Throws(InternalAsymmetricCryptoException::class)
  public fun updateTerminalPkiSession(cardApdu: ByteArray)

  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Is Card PKI Session
   * Valid](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_AsymmetricCryptoCardTransactionManagerSpi_isCardPkiSessionValid)
   *
   * @throws InternalAsymmetricCryptoException
   * @since 0.3.0
   */
  @Throws(InternalAsymmetricCryptoException::class)
  public fun isCardPkiSessionValid(cardSessionSignature: ByteArray): Boolean
}
