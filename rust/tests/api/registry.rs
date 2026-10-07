// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_token() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access_token":"sample","expires_in":9007199254740993,"issued_at":"sample","token":"sample"}"#,
    );
    client.registry().retrieve_token(None).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /registry/token"]);
}
