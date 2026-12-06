// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AccessRequestsAccessTest {

    @Test
    void listInventory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"changed_without_request\":-123456789,\"direct_outside_groups\":-2147483648,\"ending_in_7_days\":2147483647,\"roles_changed_since_request\":2147483647,\"sensitive_holders\":-2147483648},\"lines\":[{\"can_relinquish\":false,\"can_renew\":false,\"origin\":{\"kind\":\"request\",\"decided_by_platform\":false,\"request_id\":\"00000000-0000-0000-0000-000000000000\"},\"principal\":{\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"principal_type\":\"sample\"},\"through\":\"role_binding\"}],\"people\":123456789,\"service_accounts\":-2147483648,\"total\":2147483647}");
        mock.client
                .accessRequests()
                .access()
                .listInventory(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/inventory"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"can_relinquish\":false,\"can_renew\":true,\"origin\":{\"kind\":\"request\",\"decided_by_platform\":true,\"request_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"principal\":{\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"},\"through\":\"group\"}]");
        mock.client
                .accessRequests()
                .access()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/me/access"),
                mock.requests);
    }
}
