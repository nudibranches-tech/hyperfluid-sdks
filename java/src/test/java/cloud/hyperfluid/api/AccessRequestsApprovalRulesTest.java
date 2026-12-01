// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AccessRequestsApprovalRulesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"rules\":[{\"is_default\":false,\"key\":\"llm_key_limit\",\"required_approvals\":2147483647}]}");
        mock.client
                .accessRequests()
                .approvalRules()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules"),
                mock.requests);
    }

    @Test
    void preset() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"requests\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"kind\":\"endorse\"}],\"can_cancel\":false,\"can_decide\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"feature\",\"state\":\"approved\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"unchanged\":[\"permission\"]}");
        mock.client
                .accessRequests()
                .approvalRules()
                .preset(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/preset"),
                mock.requests);
    }
}
