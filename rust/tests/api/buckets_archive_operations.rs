// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .buckets()
        .archive_operations()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .buckets()
        .archive_operations()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn download() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"expires_in_seconds":-9007199254740993,"url":"sample"}"#,
    );
    client
        .buckets()
        .archive_operations()
        .download(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"]);
}
