// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"entries":[{"acknowledged":false,"announce":false,"body_markdown":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_at":"2023-12-31T23:59:59.999-05:30","title":"sample","version":"sample"}]}"#,
    );
    client.changelogs().list().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/changelogs"]);
}

#[tokio::test]
async fn create_acknowledgement() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .changelogs()
        .create_acknowledgement(decode::<hyperfluid::models::AcknowledgeChangelogsRequest>(
            r#"{"entry_ids":["00000000-0000-0000-0000-000000000000"]}"#,
        ))
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/changelogs/acknowledgements"]
    );
}
