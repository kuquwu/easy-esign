package io.github.easy.esign.struct.constant;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class SignActionTest {

    @Test
    void shouldResolveSignActionByCallbackValue() {
        SignAction action = SignAction.getByAction("SIGN_FLOW_COMPLETE");

        assertEquals(SignAction.SIGN_FLOW_COMPLETE, action);
        assertEquals("流程结束通知", action.getDescription());
    }

    @Test
    void shouldReturnNullForUnknownOrNullCallbackValue() {
        assertNull(SignAction.getByAction("UNKNOWN"));
        assertNull(SignAction.getByAction(null));
    }
}
