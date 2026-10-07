// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SuperResourceGroupsHandlersTest {

    @Test
    void listDataDockResourceGroups() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"catch_all_group\":\"sample\"}");
        mock.client
                .superResourceGroupsHandlers()
                .listDataDockResourceGroups(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups"),
                mock.requests);
    }

    @Test
    void updateDataDockResourceGroups() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .superResourceGroupsHandlers()
                .updateDataDockResourceGroups(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateDataDockResourceGroupsRequestBody
                                        .class,
                                "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups"),
                mock.requests);
    }
}
