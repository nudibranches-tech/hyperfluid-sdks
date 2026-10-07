// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersTest {

    @Test
    void listDataDockDataContainers() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers()
                .listDataDockDataContainers(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-containers"),
                mock.requests);
    }
}
