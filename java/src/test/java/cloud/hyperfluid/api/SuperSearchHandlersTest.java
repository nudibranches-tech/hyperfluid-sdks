// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SuperSearchHandlersTest {

    @Test
    void searchDataDock() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"results\":[{\"record\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"score\":-2.25,\"sources\":[\"sample\"]}],\"took_ms\":9007199254740993,\"total\":-9007199254740993}");
        mock.client
                .superSearchHandlers()
                .searchDataDock(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DataDockSearchRequest.class,
                                "{\"catalog\":\"sample\",\"columns\":[\"sample\"],\"query\":\"sample\",\"schema\":\"sample\",\"table\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/search"),
                mock.requests);
    }
}
