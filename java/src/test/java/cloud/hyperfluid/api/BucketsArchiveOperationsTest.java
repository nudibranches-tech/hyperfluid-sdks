// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class BucketsArchiveOperationsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"bucket_name\":\"sample\",\"bytes_done\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"destination_bucket_name\":\"sample\",\"destination_is_transit\":true,\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"objects_done\":9007199254740993,\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"pending\",\"strip_prefix\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client
                .buckets()
                .archiveOperations()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_name\":\"sample\",\"bytes_done\":9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"destination_bucket_name\":\"sample\",\"destination_is_transit\":true,\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"objects_done\":9007199254740993,\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"pending\",\"strip_prefix\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .buckets()
                .archiveOperations()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void download() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"expires_in_seconds\":-9007199254740993,\"url\":\"sample\"}");
        mock.client
                .buckets()
                .archiveOperations()
                .download(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"),
                mock.requests);
    }
}
