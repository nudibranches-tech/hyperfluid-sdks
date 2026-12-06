// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AccessRequestsTest {

    @Test
    void listOrganizationServiceAccountAccess() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_act_as\":[{\"display\":\"sample\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"}],\"hidden_lines\":123456789,\"lines\":[{\"can_relinquish\":true,\"can_renew\":false,\"origin\":{\"kind\":\"request\",\"decided_by_platform\":true,\"request_id\":\"00000000-0000-0000-0000-000000000000\"},\"principal\":{\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"},\"through\":\"group\"}]}");
        mock.client
                .accessRequests()
                .listOrganizationServiceAccountAccess(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/access"),
                mock.requests);
    }
}
