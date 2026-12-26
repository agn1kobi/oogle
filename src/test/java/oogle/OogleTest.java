package oogle;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class OogleTest {

    @Test
    void projectBuilds() {
        assertNotNull(new Oogle());
    }
}
