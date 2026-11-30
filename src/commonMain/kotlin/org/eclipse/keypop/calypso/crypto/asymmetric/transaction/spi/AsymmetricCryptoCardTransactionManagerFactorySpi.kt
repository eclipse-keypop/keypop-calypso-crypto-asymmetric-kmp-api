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

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Asymmetric Crypto Card
 * Transaction Manager Factory
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_AsymmetricCryptoCardTransactionManagerFactorySpi)
 *
 * @since 0.3.0
 */
public interface AsymmetricCryptoCardTransactionManagerFactorySpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, Create Card Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#op_AsymmetricCryptoCardTransactionManagerFactorySpi_createCardTransactionManager)
   *
   * @since 0.3.0
   */
  public fun createCardTransactionManager(): AsymmetricCryptoCardTransactionManagerSpi
}
