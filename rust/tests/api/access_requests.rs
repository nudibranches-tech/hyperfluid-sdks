// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_organization_service_account_access() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_act_as":[{"display":"sample","user_id":"00000000-0000-0000-0000-000000000000"}],"hidden_lines":123456789,"lines":[{"can_relinquish":true,"can_renew":false,"origin":{"kind":"request","decided_by_platform":true,"request_id":"00000000-0000-0000-0000-000000000000"},"principal":{"display":"sample","id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"},"through":"group"}]}"#,
    );
    client
        .access_requests()
        .list_organization_service_account_access(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/access"]);
}
