// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsPreviewPortsTest {

    @Test
    void listDevWorkstationPorts() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ports\":[{\"declared\":false,\"detected\":false,\"port\":2147483647}],\"skipped\":[{\"port\":-123456789,\"reason\":\"sample\"}]}");
        mock.client
                .devWorkstationsPreviewPorts()
                .listDevWorkstationPorts(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports"),
                mock.requests);
    }
}
