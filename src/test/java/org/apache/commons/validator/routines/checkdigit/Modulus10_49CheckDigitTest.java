/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.commons.validator.routines.checkdigit;

import org.junit.jupiter.api.BeforeEach;

/**
 * Test for ModulusTenCheckDigit with weights 4, 9.
 */
class Modulus10_49CheckDigitTest extends AbstractCheckDigitTest {

    private static final String BEISPIEL1 = "31822838516"; // Allegro Kurier - DHL eCommerce (PL)
    private static final String BEISPIEL2 = "31848116462";

    /**
     * Sets up routine & valid codes.
     */
    @BeforeEach
    protected void setUp() {
        routine = new ModulusTenCheckDigit(new int[] { 4, 9 });
// bei zwei Gewichten und Codes mit ungerader Länge, spielt es keine Rolle ob von rechts oder von links,
// Bsp 320 (ungerade Länge, PZ=0)
// Gewichtung von links: 12 + 18 , Summe = 30 , PZ = 0
// Gewichtung von rechts: (PZ, G1=4); 2, G2=9; 3, G3=4 ==> 18+12, Summe = 30 , PZ = 0
/*
KONFIGURATION:org.apache.commons.validator.routines.checkdigit.Modulus10_49CheckDigitTest: testCalculateValid() Code=[32] expected=[0] 
use left v=3 leftPos=1 rightPos=3 weight=4 weightedValue=12
use left v=2 leftPos=2 rightPos=2 weight=9 weightedValue=18
KONFIGURATION:org.apache.commons.validator.routines.checkdigit.Modulus10_49CheckDigitTest: testCalculateValid() Code=[32] expected=[0] 
use right v=3 leftPos=1 rightPos=3 weight=4 weightedValue=12
use right v=2 leftPos=2 rightPos=2 weight=9 weightedValue=18
       PZ v=0           rightPos=1
    // daher test mit Code 3200 (gerade Länge 4, PZ=0) hinzu
KONFIGURATION:org.apache.commons.validator.routines.checkdigit.Modulus10_49CheckDigitTest: testCalculateValid() Code=[320] expected=[0] 
use left v=3 leftPos=1 rightPos=4 weight=4 weightedValue=12
use left v=2 leftPos=2 rightPos=3 weight=9 weightedValue=18
use left v=0 leftPos=3 rightPos=2 weight=4 weightedValue=0
KONFIGURATION:org.apache.commons.validator.routines.checkdigit.Modulus10_49CheckDigitTest: testCalculateValid() Code=[320] expected=[0] 
use right v=3 leftPos=1 rightPos=4 weight=9 weightedValue=27
use right v=2 leftPos=2 rightPos=3 weight=4 weightedValue=8
use right v=0 leftPos=3 rightPos=2 weight=9 weightedValue=0
*/
        valid = new String[] { BEISPIEL1 , BEISPIEL2
            , "31842305674" // erfunden, validiert mit https://mojdhl.pl/sprawdz/szczegoly-paczki
            , "201298452277", "186718204451" // https://www.paketda.de/firmenkunden/paket-pruefziffern.html#dhl12stellig
            , "117" // 2*10 - (4+9)
            , "320" // 3*10 - (12+18)
            , "3200"// 3*10 - (12+18+0)
            };
        invalid = new String[] { "0000", "0", "", null
//            , "1234567890", "114"
            };
    }

}
