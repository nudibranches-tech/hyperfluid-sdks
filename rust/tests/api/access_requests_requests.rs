// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.access_requests().requests().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateAccessRequestBody>(r#"{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests"]
    );
}

#[tokio::test]
async fn explain() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"sample","allowed":true,"min_role":"editor","my_roles_here":["sample"],"reason":"guardrail_blocked","requestable":true,"resource_id":"sample"}]"#,
    );
    client
        .access_requests()
        .requests()
        .explain(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ExplainAccessBody>(
                r#"{"checks":[{"action":"managed_postgresql_backup:delete"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/explain"]
    );
}

#[tokio::test]
async fn list_mine() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"context_recorded":true,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":2147483647,"can_cancel":true,"can_decide":false,"can_narrow":false,"can_relinquish":false,"can_remind":false,"can_renew":false,"channel":"link","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"00000000-0000-0000-0000-000000000000","invalidated_approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","display":"sample","id":"00000000-0000-0000-0000-000000000000","invalidated_at":"2023-12-31T23:59:59.999-05:30","reason":"narrowed"}],"justification":"sample","kind":"llm_key_limit","needs_platform":true,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":false,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"required_approvals":-123456789,"rule_key":"permission_sensitive","self_endorsed":true,"state":"pending","untrusted_text":{"comments":[{"approval_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","text":"sample"}],"justification":"sample"},"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}"#,
    );
    client
        .access_requests()
        .requests()
        .list_mine(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/mine"]
    );
}

#[tokio::test]
async fn preview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"keys":["sample"],"outcome":"already_open","required_approvals":2147483647,"rule_key":"permission_sensitive","sensitive_reasons":["billable"]}"#,
    );
    client.access_requests().requests().preview("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateAccessRequestBody>(r#"{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/preview"]
    );
}

#[tokio::test]
async fn list_register() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"approvals":-2147483648,"approvers":[{"account_deleted":false,"display":"sample","email":"alice@example.com"}],"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","route":"direct"}]}"#,
    );
    client
        .access_requests()
        .requests()
        .list_register(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/register"]
    );
}

#[tokio::test]
async fn retrieve_summary() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ending_soon":[{"ends_at":"2023-12-31T23:59:59.999-05:30","label_key":"sample","request_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","scope_path":"sample"}],"mine_open":123456789,"to_review":123456789,"to_review_closing_soon":-2147483648,"to_review_hidden_need_owner":2147483647,"to_review_sensitive":-123456789}"#,
    );
    client
        .access_requests()
        .requests()
        .retrieve_summary("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/summary"]
    );
}

#[tokio::test]
async fn list_to_review() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"context_recorded":true,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":2147483647,"can_cancel":true,"can_decide":false,"can_narrow":false,"can_relinquish":false,"can_remind":false,"can_renew":false,"channel":"link","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"00000000-0000-0000-0000-000000000000","invalidated_approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","display":"sample","id":"00000000-0000-0000-0000-000000000000","invalidated_at":"2023-12-31T23:59:59.999-05:30","reason":"narrowed"}],"justification":"sample","kind":"llm_key_limit","needs_platform":true,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":false,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"required_approvals":-123456789,"rule_key":"permission_sensitive","self_endorsed":true,"state":"pending","untrusted_text":{"comments":[{"approval_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","text":"sample"}],"justification":"sample"},"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}"#,
    );
    client
        .access_requests()
        .requests()
        .list_to_review("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/to-review"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn approve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .approve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DecideAccessRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/approve"]);
}

#[tokio::test]
async fn cancel() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .cancel(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"]);
}

#[tokio::test]
async fn retrieve_impact() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"impact_hash":"sample","keys":[{"description":"sample","held_by_target":false,"key":"sample","outlives_access":true,"risk_tags":["mints_durable"]}],"requester_holds_role":false,"role_grew_since_asked":true,"roles_are_live":false,"rule":{"required_now":-123456789,"rule_key":"quota","sensitive_reasons":["mints_durable"]},"scope":{"everywhere":true},"tag_counts":{"alpha":-2147483648},"writes":[{"effect":"makes_permanent","principal":{"display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","principal_type":"sample"}}]}"#,
    );
    client
        .access_requests()
        .requests()
        .retrieve_impact(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/impact"]);
}

#[tokio::test]
async fn narrow() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .narrow(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::NarrowAccessRequestBody>(
                r#"{"comment":"sample","payload":{"target":{"type":"permission","key":"sample"}}}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/narrow"]);
}

#[tokio::test]
async fn reject() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .reject(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::RejectAccessRequestBody>(r#"{"reason":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/reject"]);
}

#[tokio::test]
async fn relinquish() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .relinquish(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/relinquish"]);
}

#[tokio::test]
async fn remind() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .access_requests()
        .requests()
        .remind(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/remind"]);
}

#[tokio::test]
async fn renew() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .renew(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::RenewAccessRequestBody>(
                r#"{"duration_hours":-2147483648,"justification":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew"]);
}

#[tokio::test]
async fn replace() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.access_requests().requests().replace("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateAccessRequestBody>(r#"{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/replace"]);
}

#[tokio::test]
async fn retry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .access_requests()
        .requests()
        .retry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"]);
}
