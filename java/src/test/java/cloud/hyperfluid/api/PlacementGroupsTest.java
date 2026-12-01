// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PlacementGroupsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"choice_allowed\":false,\"items\":[{\"id\":\"sample\",\"is_default\":false,\"machine_count\":2147483647,\"shared_pool\":false,\"zone_count\":-123456789}],\"spread\":\"Required\"}");
        mock.client
                .placementGroups()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups"),
                mock.requests);
    }
}
