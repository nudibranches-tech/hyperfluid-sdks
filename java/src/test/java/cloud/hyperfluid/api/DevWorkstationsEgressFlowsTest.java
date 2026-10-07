// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsEgressFlowsTest {

    @Test
    void listDevWorkstationEgressFlows() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"flows\":[{\"count\":-9007199254740993,\"destination\":\"sample\",\"kind\":\"identity\",\"last_seen\":\"2024-03-15T10:30:45.123+02:00\",\"verdict\":\"forwarded\"}],\"window_secs\":9007199254740993}");
        mock.client
                .devWorkstationsEgressFlows()
                .listDevWorkstationEgressFlows(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/flows"),
                mock.requests);
    }
}
