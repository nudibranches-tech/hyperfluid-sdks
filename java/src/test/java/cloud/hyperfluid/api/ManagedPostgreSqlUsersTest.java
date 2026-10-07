// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ManagedPostgreSqlUsersTest {

    @Test
    void listOrganizationManagedPostgresqlUsers() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"permission_level\":\"sample\",\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"username\":\"sample\"}]");
        mock.client
                .managedPostgreSqlUsers()
                .listOrganizationManagedPostgresqlUsers(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"),
                mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"permission_level\":\"sample\",\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"username\":\"sample\"}");
        mock.client
                .managedPostgreSqlUsers()
                .createCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateManagedPostgresqlUserCrdRequestBody
                                        .class,
                                "{\"username\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/crd"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationManagedPostgresqlUser() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"managed_postgresql_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"permission_level\":\"sample\",\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"username\":\"sample\"}");
        mock.client
                .managedPostgreSqlUsers()
                .retrieveOrganizationManagedPostgresqlUser(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationManagedPostgresqlUserCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cluster_name\":\"sample\",\"permission_level\":\"sample\",\"username\":\"sample\"}");
        mock.client
                .managedPostgreSqlUsers()
                .retrieveOrganizationManagedPostgresqlUserCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void deleteOrganizationManagedPostgresqlUserCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgreSqlUsers()
                .deleteOrganizationManagedPostgresqlUserCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void updateOrganizationManagedPostgresqlUserCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgreSqlUsers()
                .updateOrganizationManagedPostgresqlUserCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchManagedPostgresqlUserCrdRequestBody
                                        .class,
                                "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }
}
