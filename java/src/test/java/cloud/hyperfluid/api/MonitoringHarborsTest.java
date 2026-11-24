// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class MonitoringHarborsTest {

    @Test
    void retrieveContainerAppsUsage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"apps\":[{\"app_id\":\"00000000-0000-0000-0000-000000000000\",\"cpu_allocation_millicores\":-2147483648,\"cpu_millicores\":[{\"ts\":-9007199254740993}],\"instances\":[{\"name\":\"sample\",\"restarts\":-9007199254740993}],\"memory_limit_mib\":-2147483648,\"memory_mib\":[{\"ts\":9007199254740993}],\"restarts\":9007199254740993}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"range\":\"sample\"}");
        mock.client
                .monitoring()
                .harbors()
                .retrieveContainerAppsUsage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/usage"),
                mock.requests);
    }

    @Test
    void retrieveVirtualMachinesUsage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"range\":\"sample\",\"virtual_machines\":[{\"cpu_millicores\":[{\"ts\":9007199254740993}],\"memory_mib\":[{\"ts\":-9007199254740993}],\"name\":\"sample\"}]}");
        mock.client
                .monitoring()
                .harbors()
                .retrieveVirtualMachinesUsage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/usage"),
                mock.requests);
    }

    @Test
    void retrieveVolumesUsage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"volumes\":[{\"name\":\"sample\"}]}");
        mock.client
                .monitoring()
                .harbors()
                .retrieveVolumesUsage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/usage"),
                mock.requests);
    }
}
