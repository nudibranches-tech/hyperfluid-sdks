// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AirflowConnectionsTest {

    @Test
    void listOrganizationAirflowForeignConnections() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connections\":[{\"conn_id\":\"sample\",\"conn_type\":\"sample\",\"reachability\":\"disabled_by_rule\"}],\"truncated\":false}");
        mock.client
                .airflowConnections()
                .listOrganizationAirflowForeignConnections(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/foreign-connections"),
                mock.requests);
    }
}
