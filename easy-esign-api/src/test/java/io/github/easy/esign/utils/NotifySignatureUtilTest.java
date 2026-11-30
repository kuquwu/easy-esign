package io.github.easy.esign.utils;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NotifySignatureUtilTest {
    private static final String EXPECTED =
            "f7bc83f430538424b13298e6aa6fb143ef4d59a14946175997479dbc2d1a3cd8";

    @Test
    void signsTimestampSortedQueryValuesAndRawBody() {
        Map<String, String> query = new LinkedHashMap<>();
        query.put("b", "fox ");
        query.put("a", "brown ");

        String signature = NotifySignatureUtil.sign(
                "The quick ", query, "jumps over the lazy dog", "key");

        assertEquals(EXPECTED, signature);
    }

    @Test
    void verifiesValidSignatureAndRejectsInvalidOrMissingSignature() {
        Map<String, String> query = Map.of("b", "fox ", "a", "brown ");

        assertTrue(NotifySignatureUtil.verify(
                EXPECTED, "The quick ", query, "jumps over the lazy dog", "key"));
        assertFalse(NotifySignatureUtil.verify(
                EXPECTED.substring(0, EXPECTED.length() - 1) + "0",
                "The quick ", query, "jumps over the lazy dog", "key"));
        assertFalse(NotifySignatureUtil.verify(
                null, "The quick ", query, "jumps over the lazy dog", "key"));
    }
}
