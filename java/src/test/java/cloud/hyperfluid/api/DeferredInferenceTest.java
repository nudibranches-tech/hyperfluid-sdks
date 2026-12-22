// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DeferredInferenceTest {

    @Test
    void listOrganizationSapienceAsyncCounts() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"batches\":-9007199254740993,\"files\":9007199254740993,\"requests\":-9007199254740993}");
        mock.client
                .deferredInference()
                .listOrganizationSapienceAsyncCounts(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-counts"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationSapienceAsyncRetention() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"default_hours\":123456789,\"hours\":-2147483648,\"max_hours\":123456789,\"min_hours\":-2147483648,\"source\":\"organization\"}");
        mock.client
                .deferredInference()
                .retrieveOrganizationSapienceAsyncRetention(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention"),
                mock.requests);
    }

    @Test
    void updateOrganizationSapienceAsyncRetention() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"default_hours\":123456789,\"hours\":-2147483648,\"max_hours\":123456789,\"min_hours\":-2147483648,\"source\":\"organization\"}");
        mock.client
                .deferredInference()
                .updateOrganizationSapienceAsyncRetention(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetLlmAsyncRetentionBody.class,
                                "{\"hours\":-2147483648}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationSapienceAsyncUsage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"active_jobs\":-9007199254740993,\"limits\":{\"max_batch_lines\":-123456789,\"max_completion_window_hours\":-123456789,\"max_file_bytes\":-9007199254740993,\"max_queued_items_per_org\":123456789,\"max_stored_bytes_per_org\":9007199254740993,\"metadata_retention_days\":123456789,\"per_org_in_flight\":123456789},\"queued_items\":-9007199254740993,\"queued_items_limit\":9007199254740993,\"retention_hours_default\":-2147483648,\"stored_bytes\":9007199254740993,\"stored_bytes_limit\":-9007199254740993}");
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
