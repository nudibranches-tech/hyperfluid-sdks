// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}]"#,
    );
    client
        .buckets()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}"#,
    );
    client
        .buckets()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateHfBucketRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"sample","freeze_writes":true,"harbor_name":"sample","name":"sample","quota_is_default":false,"ready":true,"region":"sample","s3_gateway_enabled":true,"zone_id":"sample"}"#,
    );
    client
        .buckets()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .buckets()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}"#,
    );
    client
        .buckets()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            decode::<hyperfluid::models::PatchHfBucketRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"]
    );
}

#[tokio::test]
async fn archive_export() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .buckets()
        .archive_export(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            decode::<hyperfluid::models::ArchiveExportRequest>(
                r#"{"destination_bucket_name":"sample","destination_file_name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-export"]);
}

#[tokio::test]
async fn archive_import() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .buckets()
        .archive_import(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            decode::<hyperfluid::models::ArchiveImportRequest>(
                r#"{"destination_bucket_name":"sample","file_path":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import"]);
}

#[tokio::test]
async fn archive_import_abort_multipart() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .buckets()
        .archive_import_abort_multipart(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            decode::<hyperfluid::models::AbortMultipartUploadRequest>(
                r#"{"bucket":"sample","key":"sample","upload_id":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/abort-multipart"]);
}

#[tokio::test]
async fn archive_import_complete_multipart() {
    let (client, requests) = mock(204, None, r#""#);
    client.buckets().archive_import_complete_multipart("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "bucket_name", decode::<hyperfluid::models::CompleteMultipartUploadRequest>(r#"{"bucket":"sample","key":"sample","parts":[{"e_tag":"sample","part_number":-2147483648}],"upload_id":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/complete-multipart"]);
}

#[tokio::test]
async fn archive_import_prepare() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"upload_type":"simple","file_path":"sample","upload_url":"sample"}"#,
    );
    client.buckets().archive_import_prepare("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "bucket_name", decode::<hyperfluid::models::PrepareArchiveImportRequest>(r#"{"destination_bucket_name":"sample","destination_file_name":"sample","file_size":9007199254740993}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/prepare"]);
}

#[tokio::test]
async fn archive_operations() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .buckets()
        .archive_operations(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations"]);
}

#[tokio::test]
async fn retrieve_archive_operation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .buckets()
        .retrieve_archive_operation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn download_archive_operation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"expires_in_seconds":-9007199254740993,"url":"sample"}"#,
    );
    client
        .buckets()
        .download_archive_operation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"]);
}

#[tokio::test]
async fn list_credentials() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access_key":"sample","endpoint":"sample","secret_key":"sample"}"#,
    );
    client
        .buckets()
        .list_credentials(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/credentials"]);
}

#[tokio::test]
async fn list_objects() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"common_prefixes":["sample"],"is_truncated":false,"objects":[{"key":"sample","last_modified":"sample","size":9007199254740993}],"prefix":"sample"}"#,
    );
    client
        .buckets()
        .list_objects(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "bucket_name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects"]
    );
}
