// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"channel_ids":["00000000-0000-0000-0000-000000000000"],"signal":"sample"}]"#,
    );
    client
        .alerting_settings()
        .bindings()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .alerting_settings()
        .bindings()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "signal",
            decode::<hyperfluid::models::SetBindingsBody>(
                r#"{"channel_ids":["00000000-0000-0000-0000-000000000000"]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings/signal"]);
}
