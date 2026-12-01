// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.access_requests().requests().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateAccessRequestBody>(r#"{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests"]
    );
}

#[tokio::test]
async fn list_mine() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"total":9007199254740993}"#,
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
async fn list_to_review() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"total":9007199254740993}"#,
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
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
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
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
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
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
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
async fn reject() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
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
async fn retry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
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
