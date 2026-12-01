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

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * The equality is declared by hand because of the [ByteArray] properties; these cases are exactly
 * what the generated one would get wrong.
 */
internal class CaCertificateContentTest {

  private fun content(reference: ByteArray, aid: ByteArray? = null) =
      CaCertificateContent(
          subjectPublicKeyInfo = byteArrayOf(0x30, 0x59, 0x30, 0x13),
          publicKeyReference = reference,
          startDate = 0x20260101,
          endDate = 0x20301231,
          isAidTruncated = false,
          aid = aid,
          isCaCertificatesAuthenticationAllowed = true,
          isCardCertificatesAuthenticationAllowed = true)

  @Test
  fun comparesTheContentOfEveryArray() {
    assertEquals(content(byteArrayOf(1, 2)), content(byteArrayOf(1, 2)))
    assertEquals(content(byteArrayOf(1, 2)).hashCode(), content(byteArrayOf(1, 2)).hashCode())
  }

  @Test
  fun separatesDifferentContents() {
    assertNotEquals(content(byteArrayOf(1, 2)), content(byteArrayOf(1, 3)))
  }

  @Test
  fun treatsAnAbsentAidApartFromAPresentOne() {
    assertNotEquals(content(byteArrayOf(1, 2), aid = byteArrayOf(9)), content(byteArrayOf(1, 2)))
  }

  @Test
  fun printsEveryArrayInHexadecimal() {
    val rendered = content(byteArrayOf(0x0A, 0x0B)).toString()
    assertTrue(rendered.contains("subjectPublicKeyInfo=30593013"), rendered)
    assertTrue(rendered.contains("publicKeyReference=0A0B"), rendered)
  }
}
