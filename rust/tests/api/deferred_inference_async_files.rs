// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"api_key_id":"00000000-0000-0000-0000-000000000000","bytes":9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","expires_at":"2024-03-15T10:30:45.123+02:00","filename":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","public_id":"sample","purpose":"batch_output","site":"sample","state":"uploading"}],"has_more":true}"#,
    );
    client
        .deferred_inference()
        .async_files()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_key_id":"00000000-0000-0000-0000-000000000000","bytes":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","expires_at":"2024-03-15T10:30:45.123+02:00","filename":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_id":"sample","purpose":"batch_output","site":"sample","state":"uploading"}"#,
    );
    client
        .deferred_inference()
        .async_files()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
