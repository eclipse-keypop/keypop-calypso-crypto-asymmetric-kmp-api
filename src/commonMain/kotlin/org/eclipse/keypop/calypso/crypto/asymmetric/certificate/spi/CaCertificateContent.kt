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

/**
 * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate
 * Content](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
 *
 * @since 0.3.0
 */
public data class CaCertificateContent(
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `subjectPublicKeyInfo`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val subjectPublicKeyInfo: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `publicKeyReference`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val publicKeyReference: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `startDate`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val startDate: Long,
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `endDate`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val endDate: Long,
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `isAidTruncated`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val isAidTruncated: Boolean,
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `aid`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val aid: ByteArray?,
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `isCaCertificatesAuthenticationAllowed`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val isCaCertificatesAuthenticationAllowed: Boolean,
    /**
     * [Normative definition -- Terminal Calypso Crypto Asymmetric API 0.3, CA Certificate Content,
     * row
     * `isCardCertificatesAuthenticationAllowed`](https://docs.terminal-api.calypsonet.org/calypso-crypto-asymmetric/latest-0.3/#type_CaCertificateContent)
     *
     * @since 0.3.0
     */
    val isCardCertificatesAuthenticationAllowed: Boolean
) {

  /**
   * Declared explicitly because of the [ByteArray] properties: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   * Compared here on the contents of the arrays.
   *
   * @since 0.3.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is CaCertificateContent) return false
    return subjectPublicKeyInfo.contentEquals(other.subjectPublicKeyInfo) &&
        publicKeyReference.contentEquals(other.publicKeyReference) &&
        startDate == other.startDate &&
        endDate == other.endDate &&
        isAidTruncated == other.isAidTruncated &&
        (aid?.contentEquals(other.aid) ?: (other.aid == null)) &&
        isCaCertificatesAuthenticationAllowed == other.isCaCertificatesAuthenticationAllowed &&
        isCardCertificatesAuthenticationAllowed == other.isCardCertificatesAuthenticationAllowed
  }

  /** @since 0.3.0 */
  override fun hashCode(): Int {
    var result = subjectPublicKeyInfo.contentHashCode()
    result = 31 * result + publicKeyReference.contentHashCode()
    result = 31 * result + startDate.hashCode()
    result = 31 * result + endDate.hashCode()
    result = 31 * result + isAidTruncated.hashCode()
    result = 31 * result + (aid?.contentHashCode() ?: 0)
    result = 31 * result + isCaCertificatesAuthenticationAllowed.hashCode()
    result = 31 * result + isCardCertificatesAuthenticationAllowed.hashCode()
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals]: the generated one would print the identity
   * of each [ByteArray] rather than its contents. Rendered in uppercase hexadecimal, the form in
   * which such a value is read.
   *
   * @since 0.3.0
   */
  override fun toString(): String =
      "CaCertificateContent(" +
          "subjectPublicKeyInfo=${subjectPublicKeyInfo.toHexString(HexFormat.UpperCase)}" +
          ", publicKeyReference=${publicKeyReference.toHexString(HexFormat.UpperCase)}" +
          ", startDate=$startDate, endDate=$endDate" +
          ", isAidTruncated=$isAidTruncated" +
          ", aid=${aid?.toHexString(HexFormat.UpperCase)}" +
          ", isCaCertificatesAuthenticationAllowed=$isCaCertificatesAuthenticationAllowed" +
          ", isCardCertificatesAuthenticationAllowed=$isCardCertificatesAuthenticationAllowed)"
}
