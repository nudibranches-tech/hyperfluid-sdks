// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class MonitoringBifrostTest {

    @Test
    void listEvents() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"events\":[{\"ts\":\"sample\"}],\"range\":\"sample\",\"start\":-9007199254740993}");
        mock.client
                .monitoring()
                .bifrost()
                .listEvents(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/events"),
                mock.requests);
    }

    @Test
    void retrieveOverview() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"distinct_principals\":-9007199254740993,\"distinct_tables\":9007199254740993,\"end\":-9007199254740993,\"error_rate\":-0.000123456789,\"range\":\"sample\",\"start\":-9007199254740993,\"total_queries\":-9007199254740993}");
        mock.client
                .monitoring()
                .bifrost()
                .retrieveOverview(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/overview"),
                mock.requests);
    }
}
