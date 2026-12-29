// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OrganizationFeaturesTest {

    @Test
    void listOrgFeatures() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"features\":[{\"available\":false,\"enabled\":false,\"feature\":\"sapience_resources_enabled\",\"requestable\":true}]}");
        mock.client
                .organizationFeatures()
                .listOrgFeatures(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/features"),
                mock.requests);
    }
}
