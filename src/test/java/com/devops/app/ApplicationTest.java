
package com.devops.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationTest {

    @Test
    void homeEndpointMessageTest() {
        Application app = new Application();

        assertEquals(
            "DevOps CI/CD Pipeline is Running Successfully!",
            app.home()
        );
    }

    @Test
    void healthEndpointTest() {
        Application app = new Application();

        assertEquals("Application Status: UP", app.health());
    }
}

