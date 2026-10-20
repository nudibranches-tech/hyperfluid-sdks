// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]"#,
    );
    client
        .support()
        .tickets()
        .messages()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"author_display":"sample","author_kind":"org_user","body_markdown":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","ticket_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .support()
        .tickets()
        .messages()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateSupportMessageRequest>(
                r#"{"body_markdown":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"]);
}
