// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ManagedPostgreSqLsHarborsManagedPostgresqlsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":2147483647,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ready_instances\":-2147483648,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}]");
        mock.client
                .managedPostgreSqLs()
                .harbors()
                .managedPostgresqls()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls"),
                mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"backup_policy\":\"sample\",\"backup_schedule_suspend\":true,\"configuration\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"database_name\":\"sample\",\"engine\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"instances\":2147483647,\"name\":\"sample\",\"node_tier\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ready_instances\":-2147483648,\"slug\":\"sample\",\"storage_size\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}");
        mock.client
                .managedPostgreSqLs()
                .harbors()
                .managedPostgresqls()
                .createCrd(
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
}
