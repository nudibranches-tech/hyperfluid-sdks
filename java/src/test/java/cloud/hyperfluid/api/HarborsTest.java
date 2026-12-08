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
                        "[{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"host\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"port\":123456789,\"refresh_interval\":-2147483648,\"slug\":\"sample\",\"status\":\"Deleting\"}]");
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
    void listOrganizationEnvironmentsDirectory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "[{\"name\":\"sample\",\"slug\":\"sample\"}]");
        mock.client
                .harbors()
                .listOrganizationEnvironmentsDirectory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/directory"),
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
    void retrieveGovernance() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"discoverable\":true}");
        mock.client
                .harbors()
                .retrieveGovernance(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance"),
                mock.requests);
    }

    @Test
    void updateGovernance() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"discoverable\":true}");
        mock.client
                .harbors()
                .updateGovernance(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.EnvironmentGovernance.class,
                                "{\"discoverable\":true}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance"),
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

    @Test
    void updateNetworkIsolation() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"network_isolation\":\"strict\"}");
        mock.client
                .harbors()
                .updateNetworkIsolation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetHarborNetworkIsolationRequest.class,
                                "{\"network_isolation\":\"strict\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation"),
                mock.requests);
    }
}
