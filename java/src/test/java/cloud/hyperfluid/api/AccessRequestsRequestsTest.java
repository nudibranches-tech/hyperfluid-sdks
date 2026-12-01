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
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
    void listMine() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"kind\":\"endorse\"}],\"can_cancel\":false,\"can_decide\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"feature\",\"state\":\"approved\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"total\":9007199254740993}");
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
    void listToReview() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"kind\":\"endorse\"}],\"can_cancel\":false,\"can_decide\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":true,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"feature\",\"state\":\"approved\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"total\":9007199254740993}");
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
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
    void reject() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
    void retry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approvals\":[{\"approver\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"approve\"}],\"can_cancel\":true,\"can_decide\":false,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"decided_by_platform\":false,\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"folded\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"justification\":\"sample\",\"kind\":\"llm_key_limit\",\"needs_platform\":false,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"payload\":{\"kind\":\"permission\",\"payload\":{\"target\":{\"type\":\"permission\",\"key\":\"sample\"}}},\"requester\":{\"display\":\"sample\",\"email\":\"alice@example.com\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"required_approvals\":123456789,\"rule_key\":\"permission_sensitive\",\"state\":\"closed\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
