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

import org.apache.commons.validator.routines.checkdigit.ModulusTenCheckDigit;

/**
 * UPS tracking number Validator.
 * <p>
 * The format is 1Z[customer number][service number][sequence number][check digit]
 * </p>
 * <p>
 * Example: <br>
 * <code>1Z963V54DK46309411</code> 
 *  see <a href="https://www.paketda.de/firmenkunden/paket-pruefziffern.html#ups">paketda.de by Steffen Persiel</a>
 * </p>
 * 
 * @author EUG https://github.com/homebeaver
 * @since 2.11.1
 */
public class UPSTrackingNumberValidator {
// 1Z[6 Zeichen Kundennummer des Senders][2 Service code][7 laufende Nummer][Prüfziffer] 
    static final String PREFIX = "1Z";
    /*
     * NOTE: the first PREFIX group is non-capturing (?: ... )
     */
    private static final String REGEX = "(?:" + PREFIX + ")([A-Z0-9]{8}\\d{8})";
    static RegexValidator REGEX_VALIDATOR = new RegexValidator(REGEX);

    private static final int LEN = 16;  // without the non-capturing group

    private final CodeValidator validator = new CodeValidator(REGEX_VALIDATOR, LEN, new ModulusTenCheckDigit(new int[] { 1, 2 }));

    /** Singleton instance */
    private static final UPSTrackingNumberValidator INSTANCE = new UPSTrackingNumberValidator();

    /**
     * Return a singleton instance of the validator using the default formats
     *
     * @return A singleton instance of the validator
     */
    public static UPSTrackingNumberValidator getInstance() {
        return INSTANCE;
    }

    /**
     * Constructs a validator.
     */
    private UPSTrackingNumberValidator() { }

    /**
     * Tests whether the code is a valid UPS number.
     *
     * @param code The code to validate.
     * @return {@code true} if a UPS number, otherwise {@code false}.
     */
    public boolean isValid(final String code) {
        return validator.isValid(mapLetters(code)) && code.length()==LEN+2;
    }
    
    // transform Letters A..Z to 2..9 0..9 0..7 except the first two "1Z"
    static public String mapLetters(final String from) {
        if (from == null) return null;
        final char[] out = new char[from.length()];
        for (int i = 0; i < from.length(); i++) {
            final char c = from.charAt(i);
            final char t;
            if (i < 2) {
                t = c;
            } else if (c >= 'A' && c <= 'Z') {
                int x =	2 + Character.getNumericValue(c) - Character.getNumericValue('A');
                t = Character.forDigit(x % 10, 10);
            } else { // digits and other chars
                t = c;
            }
            out[i] = t;
        }
//        System.out.println("mapLetters " + from + "->" + new String(out));
        return new String(out);
    }

    /**
     * Checks the code is valid UPS number.
     *
     * @param code The code to validate.
     * @return the UPS number code with prefix removed and mappedLetters if valid, otherwise {@code null}.
     */
    public Object validate(final String code) {
        if (validator.getRegexValidator().isValid(code)) {
            return validator.validate(mapLetters(code));
        }
        return null;
    }

}
