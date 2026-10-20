// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AuditLogsSecurityDecisionsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"logs\":[{\"decision\":\"sample\",\"evaluated_switches\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"operation\":\"sample\",\"resource_path\":\"sample\",\"resource_type\":\"sample\",\"user_context\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"user_id\":\"sample\"}]}");
        mock.client
                .auditLogs()
                .securityDecisions()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-logs/security-decisions"),
                mock.requests);
    }
}
