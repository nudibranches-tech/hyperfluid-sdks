// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DeferredInferenceTest {

    @Test
    void retrieveOrganizationSapienceAsyncUsage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"active_jobs\":-9007199254740993,\"queued_items\":9007199254740993,\"queued_items_limit\":-9007199254740993,\"retention_hours_default\":123456789,\"stored_bytes\":-9007199254740993,\"stored_bytes_limit\":9007199254740993}");
        mock.client
                .deferredInference()
                .retrieveOrganizationSapienceAsyncUsage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-usage"),
                mock.requests);
    }
}
