// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_org_features() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"features":[{"available":false,"enabled":false,"feature":"sapience_resources_enabled","requestable":true}]}"#,
    );
    client
        .organization_features()
        .list_org_features("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/features"]
    );
}
