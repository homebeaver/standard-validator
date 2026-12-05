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
package org.apache.commons.validator.routines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.commons.validator.AbstractCommonTest;
import org.junit.jupiter.api.Test;

/**
 * Tests {@link UPSTrackingNumberValidator}.
 * 
 * @author EUG https://github.com/homebeaver
 * @since 2.11.1
 */
//extends AbstractCommonTest to init apache Logging interface LOG
public class UPSTrackingNumberValidatorTest extends AbstractCommonTest {

    private static final UPSTrackingNumberValidator VALIDATOR = UPSTrackingNumberValidator.getInstance();

     private final String[] validFormat = { "1Z5348320477773054"
          , "1Z963V54DK46309411"
          , "1ZX3483A0477773054" // 04 == UPS Saver
          , "1ZW000186871114074" // 68 == UPS Standard
          , "1Z5W38F66899090155"
    };

    private final String[] invalidFormat = { null, "" // empty
            , "\t1Z963V54DK46309411\n" // tab + validNum + new line
            , "1Z963V54DK46309411\n" // validNum + new line
            , "2Z963V54DK46309411" // falscher Prefix 2Z statt 1Z
            , "?"
            };

    @Test
    public void testInvalidFalse() {
        for (final String f : invalidFormat) {
            assertFalse(VALIDATOR.isValid(f), f);
        }
    }

    @Test
    public void testIsValidTrue() {
        for (final String f : validFormat) {
            if (log instanceof org.apache.commons.logging.impl.Jdk14Logger julLogger) {
                julLogger.getLogger().config("testIsValidTrue() Code=[" + f + "]");
            }
            assertTrue(VALIDATOR.isValid(f), f);
        }
    }

    @Test
    public void testValidate() {
        for (final String f : validFormat) {
            Object o = VALIDATOR.validate(f);
            if (log instanceof org.apache.commons.logging.impl.Jdk14Logger julLogger) {
                julLogger.getLogger().config("testValidate() Code=[" + f + "] returns "+(o==null?"nil":o));
            }
            assertTrue(o instanceof String);
            assertEquals(o, UPSTrackingNumberValidator.mapLetters(f).substring(2));
        }
        for (final String f : invalidFormat) {
            assertNull(VALIDATOR.validate(f));
        }
    }

}
