// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"runs":[{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .pipelines()
        .runs()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"run":{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}}"#,
    );
    client
        .pipelines()
        .runs()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"30m","resource_id":"sample","resource_type":"sample","sources":[{"hits":-9007199254740993}],"start":9007199254740993,"truncated":false}"#,
    );
    client
        .pipelines()
        .runs()
        .list_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}
