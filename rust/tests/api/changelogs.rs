// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"entries":[{"announce":false,"body_markdown":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_at":"2024-03-15T10:30:45.123+02:00","title":"sample","version":"sample"}]}"#,
    );
    client.changelogs().list().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/changelogs"]);
}
