package com.simplebuilding.framework.api;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Super-mod switches (O9-1 fast path): unset ids are on, a switched-off id is off, switching back on works, others stay on. */
class SubModsTest {

    @Test
    void switchesKeepTheirMeaningAroundTheFastPath() {
        assertTrue(SubMods.enabled("o9_never_set"));
        SubMods.set("o9_on", true);
        assertTrue(SubMods.enabled("o9_on"));
        SubMods.set("o9_off", false);
        assertFalse(SubMods.enabled("o9_off"));
        assertTrue(SubMods.enabled("o9_on"));
        assertTrue(SubMods.enabled("o9_never_set"));
        SubMods.set("o9_off", true);
        assertTrue(SubMods.enabled("o9_off"));
        SubMods.set("o9_off", false);
        assertFalse(SubMods.enabled("o9_off"));
        SubMods.set("o9_off", true);
    }
}
