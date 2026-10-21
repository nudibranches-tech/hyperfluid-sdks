// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_provider_versions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"versions":[{"platforms":[{"arch":"sample","os":"sample"}],"protocols":["sample"],"version":"sample"}]}"#,
    );
    client
        .terraform_registry()
        .list_provider_versions("namespace", "provider_type")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /v1/providers/namespace/provider_type/versions"]
    );
}
