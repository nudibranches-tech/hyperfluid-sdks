// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_sapience_async_counts() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"batches":-9007199254740993,"files":9007199254740993,"requests":-9007199254740993}"#,
    );
    client
        .deferred_inference()
        .list_organization_sapience_async_counts(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-counts"]
    );
}

#[tokio::test]
async fn retrieve_organization_sapience_async_retention() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available":false,"default_hours":123456789,"hours":-2147483648,"max_hours":123456789,"min_hours":-2147483648,"source":"organization"}"#,
    );
    client
        .deferred_inference()
        .retrieve_organization_sapience_async_retention(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention"]);
}

#[tokio::test]
async fn update_organization_sapience_async_retention() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available":false,"default_hours":123456789,"hours":-2147483648,"max_hours":123456789,"min_hours":-2147483648,"source":"organization"}"#,
    );
    client
        .deferred_inference()
        .update_organization_sapience_async_retention(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetLlmAsyncRetentionBody>(r#"{"hours":-2147483648}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention"]);
}

#[tokio::test]
async fn retrieve_organization_sapience_async_usage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"active_jobs":-9007199254740993,"limits":{"max_batch_lines":-123456789,"max_completion_window_hours":-123456789,"max_file_bytes":-9007199254740993,"max_queued_items_per_org":123456789,"max_stored_bytes_per_org":9007199254740993,"metadata_retention_days":123456789,"per_org_in_flight":123456789},"queued_items":-9007199254740993,"queued_items_limit":9007199254740993,"retention_hours_default":-2147483648,"stored_bytes":9007199254740993,"stored_bytes_limit":-9007199254740993}"#,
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
