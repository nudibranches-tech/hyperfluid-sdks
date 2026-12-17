// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"policies":[{"policy":"dev_workstations_service_link_consumer","value":{"type":"bool","value":true}}]}"#,
    );
    client
        .security_policies()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies"]
    );
}
