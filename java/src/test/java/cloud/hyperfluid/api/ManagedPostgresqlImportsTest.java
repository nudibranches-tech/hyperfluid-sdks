// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ManagedPostgresqlImportsTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_name\":\"sample\",\"compression\":\"none\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"db_username\":\"sample\",\"file_name\":\"sample\",\"format\":\"tar\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"object_key\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Restoring\",\"size_bytes\":9007199254740993,\"slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .managedPostgresqlImports()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_name\":\"sample\",\"cluster_name\":\"sample\",\"compression\":\"none\",\"conditions\":[{\"message\":\"sample\",\"reason\":\"sample\",\"status\":\"sample\",\"type\":\"sample\"}],\"file_name\":\"sample\",\"format\":\"tar\",\"object_key\":\"sample\",\"size_bytes\":-9007199254740993,\"user_name\":\"sample\"}");
        mock.client
                .managedPostgresqlImports()
                .retrieveCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void deleteCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgresqlImports()
                .deleteCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void listLogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"containers\":[{\"container\":\"sample\",\"lines\":[\"sample\"]}]}");
        mock.client
                .managedPostgresqlImports()
                .listLogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }

    @Test
    void listOrganizationManagedPostgresqlImports() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"bucket_name\":\"sample\",\"compression\":\"gzip\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"db_username\":\"sample\",\"file_name\":\"sample\",\"format\":\"plain\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"object_key\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"Deleting\",\"size_bytes\":-9007199254740993,\"slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .managedPostgresqlImports()
                .listOrganizationManagedPostgresqlImports(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports"),
                mock.requests);
    }

    @Test
    void importsAbortMultipartOrganizationManagedPostgresql() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgresqlImports()
                .importsAbortMultipartOrganizationManagedPostgresql(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models
                                        .AbortManagedPostgresqlImportUploadRequestBody.class,
                                "{\"bucket_name\":\"sample\",\"object_key\":\"sample\",\"upload_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/abort-multipart"),
                mock.requests);
    }

    @Test
    void completeUpload() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgresqlImports()
                .completeUpload(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models
                                        .CompleteManagedPostgresqlImportUploadRequestBody.class,
                                "{\"bucket_name\":\"sample\",\"object_key\":\"sample\",\"parts\":[{\"e_tag\":\"sample\",\"part_number\":-2147483648}],\"upload_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/complete-multipart"),
                mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_name\":\"sample\",\"compression\":\"none\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"db_username\":\"sample\",\"file_name\":\"sample\",\"format\":\"tar\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"object_key\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"Restoring\",\"size_bytes\":9007199254740993,\"slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .managedPostgresqlImports()
                .createCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateManagedPostgresqlImportCrdRequestBody
                                        .class,
                                "{\"bucket_name\":\"sample\",\"format\":\"custom\",\"managed_postgresql_user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_key\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/crd"),
                mock.requests);
    }

    @Test
    void importsPrepareUploadOrganizationManagedPostgresql() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_name\":\"sample\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"file_name\":\"sample\",\"object_key\":\"sample\",\"upload\":{\"upload_type\":\"simple\",\"upload_url\":\"sample\"}}");
        mock.client
                .managedPostgresqlImports()
                .importsPrepareUploadOrganizationManagedPostgresql(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models
                                        .PrepareManagedPostgresqlImportUploadRequestBody.class,
                                "{\"bucket_name\":\"sample\",\"file_name\":\"sample\",\"size_bytes\":-9007199254740993}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/prepare-upload"),
                mock.requests);
    }
}
