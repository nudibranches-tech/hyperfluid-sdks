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
                        "{\"rules\":[{\"is_default\":false,\"key\":\"service_account\",\"legacy_default\":true,\"required_approvals\":-2147483648}]}");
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
    void listHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"applied_at\":\"2023-12-31T23:59:59.999-05:30\",\"approvals\":123456789,\"rule_key\":\"permission\",\"to\":-123456789}]");
        mock.client
                .accessRequests()
                .approvalRules()
                .listHistory(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/history"),
                mock.requests);
    }

    @Test
    void preset() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"requests\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"context_recorded\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":2147483647,\"can_cancel\":true,\"can_decide\":false,\"can_narrow\":false,\"can_relinquish\":false,\"can_remind\":false,\"can_renew\":false,\"channel\":\"link\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_at\":\"2023-12-31T23:59:59.999-05:30\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":false,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"required_approvals\":-123456789,\"rule_key\":\"permission_sensitive\",\"self_endorsed\":true,\"state\":\"pending\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"unchanged\":[\"permission\"]}");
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
