// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_organization_sapience_async_usage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"active_jobs":-9007199254740993,"queued_items":9007199254740993,"queued_items_limit":-9007199254740993,"retention_hours_default":123456789,"stored_bytes":-9007199254740993,"stored_bytes_limit":9007199254740993}"#,
    );
    client
        .deferred_inference()
        .retrieve_organization_sapience_async_usage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-usage"]
    );
}
