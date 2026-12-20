// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AccessRequestsRequestsTest {

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateAccessRequestBody.class,
                                "{\"justification\":\"sample\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}}"));
        assertEquals(
                List.of("POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests"),
                mock.requests);
    }

    @Test
    void explain() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"sample\",\"allowed\":true,\"min_role\":\"editor\",\"my_roles_here\":[\"sample\"],\"reason\":\"guardrail_blocked\",\"requestable\":true,\"resource_id\":\"sample\"}]");
        mock.client
                .accessRequests()
                .requests()
                .explain(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ExplainAccessBody.class,
                                "{\"checks\":[{\"action\":\"managed_postgresql_backup:delete\"}]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/explain"),
                mock.requests);
    }

    @Test
    void listMine() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"context_recorded\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":2147483647,\"can_cancel\":true,\"can_decide\":false,\"can_narrow\":false,\"can_relinquish\":false,\"can_remind\":false,\"can_renew\":false,\"channel\":\"link\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_at\":\"2023-12-31T23:59:59.999-05:30\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":false,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"required_approvals\":-123456789,\"rule_key\":\"permission_sensitive\",\"self_endorsed\":true,\"state\":\"pending\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"total\":9007199254740993}");
        mock.client
                .accessRequests()
                .requests()
                .listMine(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/mine"),
                mock.requests);
    }

    @Test
    void preview() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"keys\":[\"sample\"],\"outcome\":\"already_open\",\"required_approvals\":2147483647,\"rule_key\":\"permission_sensitive\",\"sensitive_reasons\":[\"billable\"]}");
        mock.client
                .accessRequests()
                .requests()
                .preview(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateAccessRequestBody.class,
                                "{\"justification\":\"sample\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/preview"),
                mock.requests);
    }

    @Test
    void listRegister() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"approvals\":-2147483648,\"approvers\":[{\"account_deleted\":false,\"display\":\"sample\",\"email\":\"alice@example.com\"}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"route\":\"direct\"}]}");
        mock.client
                .accessRequests()
                .requests()
                .listRegister(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/register"),
                mock.requests);
    }

    @Test
    void retrieveSummary() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ending_soon\":[{\"ends_at\":\"2023-12-31T23:59:59.999-05:30\",\"label_key\":\"sample\",\"request_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"scope_path\":\"sample\"}],\"mine_open\":123456789,\"to_review\":123456789,\"to_review_closing_soon\":-2147483648,\"to_review_hidden_need_owner\":2147483647,\"to_review_sensitive\":-123456789}");
        mock.client
                .accessRequests()
                .requests()
                .retrieveSummary(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/summary"),
                mock.requests);
    }

    @Test
    void listToReview() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"context_recorded\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":2147483647,\"can_cancel\":true,\"can_decide\":false,\"can_narrow\":false,\"can_relinquish\":false,\"can_remind\":false,\"can_renew\":false,\"channel\":\"link\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_approvals\":[{\"approved_at\":\"2023-12-31T23:59:59.999-05:30\",\"display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"invalidated_at\":\"2023-12-31T23:59:59.999-05:30\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":false,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"required_approvals\":-123456789,\"rule_key\":\"permission_sensitive\",\"self_endorsed\":true,\"state\":\"pending\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"total\":9007199254740993}");
        mock.client
                .accessRequests()
                .requests()
                .listToReview(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/to-review"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void approve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .approve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DecideAccessRequestBody.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/approve"),
                mock.requests);
    }

    @Test
    void cancel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .cancel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"),
                mock.requests);
    }

    @Test
    void retrieveImpact() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"impact_hash\":\"sample\",\"keys\":[{\"description\":\"sample\",\"held_by_target\":false,\"key\":\"sample\",\"outlives_access\":true,\"risk_tags\":[\"mints_durable\"]}],\"requester_holds_role\":false,\"role_grew_since_asked\":true,\"roles_are_live\":false,\"rule\":{\"required_now\":-123456789,\"rule_key\":\"quota\",\"sensitive_reasons\":[\"mints_durable\"]},\"scope\":{\"everywhere\":true},\"tag_counts\":{\"alpha\":-2147483648},\"writes\":[{\"effect\":\"makes_permanent\",\"principal\":{\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"principal_type\":\"sample\"}}]}");
        mock.client
                .accessRequests()
                .requests()
                .retrieveImpact(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/impact"),
                mock.requests);
    }

    @Test
    void narrow() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .narrow(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.NarrowAccessRequestBody.class,
                                "{\"comment\":\"sample\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/narrow"),
                mock.requests);
    }

    @Test
    void reject() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .reject(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RejectAccessRequestBody.class,
                                "{\"reason\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/reject"),
                mock.requests);
    }

    @Test
    void relinquish() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .relinquish(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/relinquish"),
                mock.requests);
    }

    @Test
    void remind() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .accessRequests()
                .requests()
                .remind(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/remind"),
                mock.requests);
    }

    @Test
    void renew() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .renew(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RenewAccessRequestBody.class,
                                "{\"duration_hours\":-2147483648,\"justification\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew"),
                mock.requests);
    }

    @Test
    void replace() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .replace(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateAccessRequestBody.class,
                                "{\"justification\":\"sample\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/replace"),
                mock.requests);
    }

    @Test
    void retry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"context_recorded\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"endorse\"}],\"approvals_count\":123456789,\"can_cancel\":false,\"can_decide\":true,\"can_narrow\":false,\"can_relinquish\":true,\"can_remind\":false,\"can_renew\":true,\"channel\":\"console\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"folded\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_approvals\":[{\"approved_at\":\"2024-03-15T10:30:45.123+02:00\",\"display\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"invalidated_at\":\"2024-03-15T10:30:45.123+02:00\",\"reason\":\"narrowed\"}],\"justification\":\"sample\",\"kind\":\"permission\",\"needs_platform\":true,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"platform_second_approver\":true,\"read_only\":false,\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":-2147483648,\"rule_key\":\"service_account\",\"self_endorsed\":false,\"state\":\"approved\",\"untrusted_text\":{\"comments\":[{\"approval_id\":\"00000000-0000-0000-0000-000000000000\",\"text\":\"sample\"}],\"justification\":\"sample\"},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .accessRequests()
                .requests()
                .retry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"),
                mock.requests);
    }
}
