// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_version() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"version":"sample"}"#);
    client.cli().retrieve_version().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/cli/version"]);
}
