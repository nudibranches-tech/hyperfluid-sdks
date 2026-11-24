// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class BucketsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"harbor_name\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"zone_id\":\"sample\"}]");
        mock.client
                .buckets()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"harbor_name\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"zone_id\":\"sample\"}");
        mock.client
                .buckets()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateHfBucketRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config_applied\":{\"state\":\"pending\"},\"created_at\":\"sample\",\"freeze_writes\":false,\"harbor_name\":\"sample\",\"name\":\"sample\",\"quota_is_default\":true,\"ready\":false,\"region\":\"sample\",\"s3_gateway_enabled\":true,\"tags\":{\"managed\":true},\"zone_id\":\"sample\"}");
        mock.client
                .buckets()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .buckets()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"harbor_name\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"ready\":false,\"zone_id\":\"sample\"}");
        mock.client
                .buckets()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchHfBucketRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"),
                mock.requests);
    }

    @Test
    void archiveExport() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_bucket_name\":\"sample\",\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"processing\",\"strip_prefix\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .buckets()
                .archiveExport(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ArchiveExportRequest.class,
                                "{\"destination_bucket_name\":\"sample\",\"destination_file_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-export"),
                mock.requests);
    }

    @Test
    void archiveImport() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"destination_bucket_name\":\"sample\",\"file_name\":\"sample\",\"file_type\":\"application/zip\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"operation_type\":\"import\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"processing\",\"strip_prefix\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .buckets()
                .archiveImport(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ArchiveImportRequest.class,
                                "{\"destination_bucket_name\":\"sample\",\"file_path\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import"),
                mock.requests);
    }

    @Test
    void archiveImportAbortMultipart() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .buckets()
                .archiveImportAbortMultipart(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AbortMultipartUploadRequest.class,
                                "{\"bucket\":\"sample\",\"key\":\"sample\",\"upload_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/abort-multipart"),
                mock.requests);
    }

    @Test
    void archiveImportCompleteMultipart() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .buckets()
                .archiveImportCompleteMultipart(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CompleteMultipartUploadRequest.class,
                                "{\"bucket\":\"sample\",\"key\":\"sample\",\"parts\":[{\"e_tag\":\"sample\",\"part_number\":-2147483648}],\"upload_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/complete-multipart"),
                mock.requests);
    }

    @Test
    void archiveImportPrepare() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"upload_type\":\"simple\",\"file_path\":\"sample\",\"upload_url\":\"sample\"}");
        mock.client
                .buckets()
                .archiveImportPrepare(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PrepareArchiveImportRequest.class,
                                "{\"destination_bucket_name\":\"sample\",\"destination_file_name\":\"sample\",\"file_size\":9007199254740993}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/prepare"),
                mock.requests);
    }

    @Test
    void listCredentials() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access_key\":\"sample\",\"endpoint\":\"sample\",\"secret_key\":\"sample\"}");
        mock.client
                .buckets()
                .listCredentials(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/credentials"),
                mock.requests);
    }

    @Test
    void retrieveLifecycle() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"pending\":true,\"platform_abort_incomplete_multipart_days\":-2147483648,\"rules\":[{\"status\":\"disabled\"}],\"transition_classes\":[\"sample\"],\"transition_minimum_object_size\":\"sample\"}");
        mock.client
                .buckets()
                .retrieveLifecycle(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle"),
                mock.requests);
    }

    @Test
    void updateLifecycle() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"pending\":true,\"platform_abort_incomplete_multipart_days\":-2147483648,\"rules\":[{\"status\":\"disabled\"}],\"transition_classes\":[\"sample\"],\"transition_minimum_object_size\":\"sample\"}");
        mock.client
                .buckets()
                .updateLifecycle(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetBucketLifecycleRequest.class,
                                "{\"rules\":[{\"status\":\"enabled\"}]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle"),
                mock.requests);
    }

    @Test
    void deleteLifecycle() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"pending\":true,\"platform_abort_incomplete_multipart_days\":-2147483648,\"rules\":[{\"status\":\"disabled\"}],\"transition_classes\":[\"sample\"],\"transition_minimum_object_size\":\"sample\"}");
        mock.client
                .buckets()
                .deleteLifecycle(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/lifecycle"),
                mock.requests);
    }

    @Test
    void retrieveObjectLock() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"managed\":false,\"pending\":true,\"status\":\"not_enabled\"}");
        mock.client
                .buckets()
                .retrieveObjectLock(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-lock"),
                mock.requests);
    }

    @Test
    void updateObjectLock() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"managed\":false,\"pending\":true,\"status\":\"not_enabled\"}");
        mock.client
                .buckets()
                .updateObjectLock(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetBucketObjectLockRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/object-lock"),
                mock.requests);
    }

    @Test
    void deleteTags() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .buckets()
                .deleteTags(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags"),
                mock.requests);
    }

    @Test
    void retrieveVersioning() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"status\":\"unversioned\"}");
        mock.client
                .buckets()
                .retrieveVersioning(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/versioning"),
                mock.requests);
    }

    @Test
    void updateVersioning() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available\":false,\"status\":\"unversioned\"}");
        mock.client
                .buckets()
                .updateVersioning(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetBucketVersioningRequest.class,
                                "{\"status\":\"suspended\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/versioning"),
                mock.requests);
    }
}
