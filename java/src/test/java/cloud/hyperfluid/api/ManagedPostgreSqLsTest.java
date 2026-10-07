// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ManagedPostgreSqLsTest {

    @Test
    void listOrganizationHarborManagedPostgresqls() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":-123456789,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ready_instances\":-123456789,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"version\":\"sample\"}]");
        mock.client
                .managedPostgreSqLs()
                .listOrganizationHarborManagedPostgresqls(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls"),
                mock.requests);
    }

    @Test
    void createManagedPostgresqlCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":-123456789,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ready_instances\":-123456789,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"version\":\"sample\"}");
        mock.client
                .managedPostgreSqLs()
                .createManagedPostgresqlCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateManagedPostgresqlCrdRequestBody.class,
                                "{\"database_name\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/crd"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationManagedPostgresql() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":-123456789,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ready_instances\":-123456789,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"version\":\"sample\"}");
        mock.client
                .managedPostgreSqLs()
                .retrieveOrganizationManagedPostgresql(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationManagedPostgresqlCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"enable_superuser_access\":false,\"engine\":\"sample\",\"expose_to_internet\":false,\"has_backup\":true,\"has_pooler\":false,\"instances\":2147483647,\"storage_size\":\"sample\",\"version\":\"sample\"}");
        mock.client
                .managedPostgreSqLs()
                .retrieveOrganizationManagedPostgresqlCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void deleteOrganizationManagedPostgresqlCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgreSqLs()
                .deleteOrganizationManagedPostgresqlCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void updateOrganizationManagedPostgresqlCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgreSqLs()
                .updateOrganizationManagedPostgresqlCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchManagedPostgresqlCrdRequestBody.class,
                                "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void listOrganizationManagedPostgresqlLogs() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        try (var stream =
                mock.client
                        .managedPostgreSqLs()
                        .listOrganizationManagedPostgresqlLogs(
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                java.util.UUID.fromString(
                                        "3fa85f64-5717-4562-b3fc-2c963f66afa6"))) {
            stream.forEach(event -> {});
        }
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }
}
