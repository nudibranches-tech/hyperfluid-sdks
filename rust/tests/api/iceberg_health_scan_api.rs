// this file is @generated
use crate::mock;

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"scan":{"data_container_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":2147483647,"tables_scanned":-123456789}}"#,
    );
    client
        .iceberg_health()
        .scan()
        .create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan"]
    );
}

#[tokio::test]
async fn retrieve_latest() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":-123456789,"tables_scanned":123456789}"#,
    );
    client
        .iceberg_health()
        .scan()
        .retrieve_latest("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest"]
    );
}
