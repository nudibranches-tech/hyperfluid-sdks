// this file is @generated
use crate::mock;

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access_key_id":"sample","endpoint":"sample","internal_endpoint":"sample","region":"sample","secret_access_key":"sample","session_token":"sample","tenant":"sample"}"#,
    );
    client
        .s3_sessions()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-sessions"]
    );
}
