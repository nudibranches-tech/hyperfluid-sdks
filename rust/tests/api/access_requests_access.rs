// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_inventory() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"counts":{"changed_without_request":-123456789,"direct_outside_groups":-2147483648,"ending_in_7_days":2147483647,"roles_changed_since_request":2147483647,"sensitive_holders":-2147483648},"lines":[{"can_relinquish":false,"can_renew":false,"origin":{"kind":"request","decided_by_platform":false,"request_id":"00000000-0000-0000-0000-000000000000"},"principal":{"display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","principal_type":"sample"},"through":"role_binding"}],"people":123456789,"service_accounts":-2147483648,"total":2147483647}"#,
    );
    client
        .access_requests()
        .access()
        .list_inventory(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/inventory"]
    );
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"can_relinquish":false,"can_renew":true,"origin":{"kind":"request","decided_by_platform":true,"request_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"principal":{"display":"sample","id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"},"through":"group"}]"#,
    );
    client
        .access_requests()
        .access()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/me/access"]
    );
}
