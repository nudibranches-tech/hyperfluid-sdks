// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_data_container_optimize() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"analyze_statistics_enabled":false,"compact_files_enabled":true,"created_at":"2024-03-15T10:30:45.123+02:00","data_container_id":"00000000-0000-0000-0000-000000000000","exclude_patterns":["sample"],"expire_snapshots_enabled":false,"id":"00000000-0000-0000-0000-000000000000","include_patterns":["sample"],"max_parallel_tables":-2147483648,"remove_orphan_files_enabled":false,"schedule":"sample","skip_unchanged":false,"suspend":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .iceberg_optimize()
        .retrieve_data_container_optimize("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"]
    );
}

#[tokio::test]
async fn update_data_container_optimize() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"analyze_statistics_enabled":false,"compact_files_enabled":true,"created_at":"2024-03-15T10:30:45.123+02:00","data_container_id":"00000000-0000-0000-0000-000000000000","exclude_patterns":["sample"],"expire_snapshots_enabled":false,"id":"00000000-0000-0000-0000-000000000000","include_patterns":["sample"],"max_parallel_tables":-2147483648,"remove_orphan_files_enabled":false,"schedule":"sample","skip_unchanged":false,"suspend":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .iceberg_optimize()
        .update_data_container_optimize(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpsertOptimizeConfigRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"]
    );
}

#[tokio::test]
async fn delete_data_container_optimize() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .iceberg_optimize()
        .delete_data_container_optimize("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"]
    );
}

#[tokio::test]
async fn list_data_container_optimize_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","optimize_config_id":"00000000-0000-0000-0000-000000000000","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","trigger_source":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .iceberg_optimize()
        .list_data_container_optimize_history(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/history"]
    );
}

#[tokio::test]
async fn retrieve_data_container_optimize_summary() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bytes_reclaimed":9007199254740993,"files_removed":-9007199254740993,"runs_failed":-9007199254740993,"runs_running":9007199254740993,"runs_succeeded":-9007199254740993,"runs_total":9007199254740993,"snapshots_expired":-9007199254740993,"window_days":-2147483648}"#,
    );
    client
        .iceberg_optimize()
        .retrieve_data_container_optimize_summary(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/summary"]
    );
}

#[tokio::test]
async fn optimize_trigger_data_container() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","optimize_config_id":"00000000-0000-0000-0000-000000000000","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","trigger_source":"sample"}"#,
    );
    client
        .iceberg_optimize()
        .optimize_trigger_data_container("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/trigger"]
    );
}
