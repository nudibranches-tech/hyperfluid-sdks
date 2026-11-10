// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VolumeBackendsTest {

    @Test
    void retrieveOrganizationHarborStorageBudget() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budget\":{},\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_by\":\"sample\"}");
        mock.client
                .volumeBackends()
                .retrieveOrganizationHarborStorageBudget(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"),
                mock.requests);
    }

    @Test
    void updateOrganizationHarborStorageBudget() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budget\":{},\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_by\":\"sample\"}");
        mock.client
                .volumeBackends()
                .updateOrganizationHarborStorageBudget(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.HarborStorageBudget.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"),
                mock.requests);
    }

    @Test
    void deleteOrganizationHarborStorageBudget() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .volumeBackends()
                .deleteOrganizationHarborStorageBudget(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"),
                mock.requests);
    }

    @Test
    void listOrganizationStorageBudgets() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budgets\":[{\"budget\":{},\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"harbor_slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_by\":\"sample\"}]}");
        mock.client
                .volumeBackends()
                .listOrganizationStorageBudgets(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budgets"),
                mock.requests);
    }

    @Test
    void listOrganizationStorageLimits() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"backends\":[\"sample\"],\"cells\":[{\"inert\":false,\"key\":\"sample\",\"over_limit\":true,\"scope\":\"backend_product\",\"status\":\"ok\",\"unit\":\"sample\"}],\"harbors\":[{\"budget\":{},\"cells\":[{\"budget\":-9007199254740993,\"clipped\":true,\"effective\":-9007199254740993,\"key\":\"sample\",\"over_limit\":false,\"scope\":\"total\",\"status\":\"ok\",\"usage\":9007199254740993}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_slug\":\"sample\"}],\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"products\":[\"VirtualMachine\"],\"unplaced_gib\":9007199254740993}");
        mock.client
                .volumeBackends()
                .listOrganizationStorageLimits(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-limits"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"catalogue\":\"Enforced\",\"items\":[{\"access_modes\":[\"ReadWriteOnce\"],\"display_name\":\"sample\",\"id\":\"sample\",\"is_default\":false,\"ready\":false,\"volume_modes\":[\"Filesystem\"]}]}");
        mock.client
                .volumeBackends()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backends"),
                mock.requests);
    }
}
