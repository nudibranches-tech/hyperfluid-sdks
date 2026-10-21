// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"expected_revision":9007199254740993,"kind":"progress","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_id":"00000000-0000-0000-0000-000000000000","revision":9007199254740993,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .atlas()
        .entries()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AtlasSaveEntry>(
                r#"{"expected_revision":9007199254740993,"kind":"progress"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"content":{"expected_revision":9007199254740993,"kind":"collection"},"created_at":"2023-12-31T23:59:59.999-05:30","revision":9007199254740993}]"#,
    );
    client
        .atlas()
        .entries()
        .list_history(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history"]);
}
