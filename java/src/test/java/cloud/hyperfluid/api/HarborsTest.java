// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class HarborsTest {

    @Test
    void listDataDocks() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"description\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"host\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"port\":-123456789,\"refresh_interval\":123456789,\"slug\":\"sample\",\"status\":\"Online\"}]");
        mock.client
                .harbors()
                .listDataDocks(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks"),
                mock.requests);
    }

    @Test
    void enableSqlEngine() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"data_dock_slug\":\"sample\"}");
        mock.client
                .harbors()
                .enableSqlEngine(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.EnableSqlEngineRequest.class,
                                "{\"name\":\"sample\",\"slug\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql-engine/enable"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"namespace\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\"}]");
        mock.client
                .harbors()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors"),
                mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"namespace\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\"}");
        mock.client
                .harbors()
                .createCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateHarborCrdRequestBody.class,
                                "{\"name\":\"sample\",\"slug\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd"),
                mock.requests);
    }

    @Test
    void deleteCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .harbors()
                .deleteCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "harbor_slug");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd/harbor_slug"),
                mock.requests);
    }

    @Test
    void retrieveNetworkIsolation() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"network_isolation\":\"strict\"}");
        mock.client
                .harbors()
                .retrieveNetworkIsolation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation"),
                mock.requests);
    }
}
