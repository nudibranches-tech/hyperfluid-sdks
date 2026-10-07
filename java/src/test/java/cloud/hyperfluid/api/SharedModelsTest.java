// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SharedModelsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"cpu\":\"sample\",\"gpu\":-2147483648,\"kind\":\"sample\",\"memory\":\"sample\",\"model_type\":\"sample\",\"name\":\"sample\",\"phase\":\"sample\",\"runtime\":\"sample\"}]");
        mock.client.sharedModels().list();
        assertEquals(List.of("GET /api/v1/shared-models"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cpu\":\"sample\",\"gpu\":-2147483648,\"kind\":\"sample\",\"memory\":\"sample\",\"model_type\":\"sample\",\"name\":\"sample\",\"phase\":\"sample\",\"runtime\":\"sample\"}");
        mock.client.sharedModels().retrieve("name");
        assertEquals(List.of("GET /api/v1/shared-models/name"), mock.requests);
    }
}
