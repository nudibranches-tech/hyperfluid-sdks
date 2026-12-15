// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SecurityPoliciesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"policies\":[{\"policy\":\"dev_workstations_service_link_consumer\",\"value\":{\"type\":\"bool\",\"value\":true}}]}");
        mock.client
                .securityPolicies()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies"),
                mock.requests);
    }
}
