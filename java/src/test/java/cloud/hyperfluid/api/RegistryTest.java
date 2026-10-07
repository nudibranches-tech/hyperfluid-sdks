// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RegistryTest {

    @Test
    void retrieveToken() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access_token\":\"sample\",\"expires_in\":9007199254740993,\"issued_at\":\"sample\",\"token\":\"sample\"}");
        mock.client.registry().retrieveToken();
        assertEquals(List.of("GET /registry/token"), mock.requests);
    }
}
