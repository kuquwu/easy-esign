package io.github.easy.esign.struct.constant;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SigningStatusTest {

    @Test
    void recognizesFlowStatesUsedForRejectionAndCompletion() {
        assertTrue(SignFlowStatus.SIGNING.matches(1));
        assertTrue(SignFlowStatus.COMPLETED.matches(2));
        assertTrue(SignFlowStatus.REVOKED.matches(3));
        assertTrue(SignFlowStatus.EXPIRED.matches(5));
        assertTrue(SignFlowStatus.REFUSED.matches(7));
        assertEquals("已撤销", SignFlowStatus.REVOKED.getDescription());
    }

    @Test
    void distinguishesSignerStatesFromCallbackResults() {
        assertTrue(SignerStatus.SIGNING.matches(1));
        assertTrue(SignerStatus.SIGNED.matches(2));
        assertTrue(SignerStatus.PENDING_APPROVAL.matches(3));
        assertTrue(SignResult.COMPLETED.matches(2));
        assertFalse(SignResult.COMPLETED.matches(3));
    }

    @Test
    void ignoresMissingOrUnknownStatusCodes() {
        for (SignFlowStatus status : SignFlowStatus.values()) {
            assertFalse(status.matches(null));
            assertFalse(status.matches(99));
        }
        for (SignerStatus status : SignerStatus.values()) {
            assertFalse(status.matches(null));
            assertFalse(status.matches(99));
        }
        assertFalse(SignResult.COMPLETED.matches(null));
        assertFalse(SignResult.COMPLETED.matches(99));
    }
}
