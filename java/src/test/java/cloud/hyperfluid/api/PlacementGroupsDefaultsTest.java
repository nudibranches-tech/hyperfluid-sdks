// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PlacementGroupsDefaultsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"editable\":false,\"effective\":true,\"group\":\"sample\",\"product\":\"VirtualMachine\",\"shared_pool\":true}]}");
        mock.client
                .placementGroups()
                .defaults()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .placementGroups()
                .defaults()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetPlacementDefaultRequest.class,
                                "{\"product\":\"ManagedPostgreSQL\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults"),
                mock.requests);
    }
}
