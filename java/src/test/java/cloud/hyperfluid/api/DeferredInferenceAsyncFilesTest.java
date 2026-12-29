// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DeferredInferenceAsyncFilesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"bytes\":9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"filename\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"public_id\":\"sample\",\"purpose\":\"batch_output\",\"site\":\"sample\",\"state\":\"uploading\"}],\"has_more\":true}");
        mock.client
                .deferredInference()
                .asyncFiles()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"bytes\":-9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"filename\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"public_id\":\"sample\",\"purpose\":\"batch_output\",\"site\":\"sample\",\"state\":\"uploading\"}");
        mock.client
                .deferredInference()
                .asyncFiles()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
