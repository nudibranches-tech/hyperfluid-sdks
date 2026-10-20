// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CliTest {

    @Test
    void retrieveVersion() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"version\":\"sample\"}");
        mock.client.cli().retrieveVersion();
        assertEquals(List.of("GET /api/v1/cli/version"), mock.requests);
    }
}
