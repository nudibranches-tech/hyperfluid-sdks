// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","compression":"none","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"tar","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Restoring","size_bytes":9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .managed_postgresql_imports()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn retrieve_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","cluster_name":"sample","compression":"none","conditions":[{"message":"sample","reason":"sample","status":"sample","type":"sample"}],"file_name":"sample","format":"tar","object_key":"sample","size_bytes":-9007199254740993,"user_name":"sample"}"#,
    );
    client
        .managed_postgresql_imports()
        .retrieve_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn delete_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .managed_postgresql_imports()
        .delete_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn list_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"containers":[{"container":"sample","lines":["sample"]}]}"#,
    );
    client
        .managed_postgresql_imports()
        .list_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_organization_managed_postgresql_imports() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"bucket_name":"sample","compression":"gzip","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"plain","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"Deleting","size_bytes":-9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .managed_postgresql_imports()
        .list_organization_managed_postgresql_imports(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports"]);
}

#[tokio::test]
async fn imports_abort_multipart_organization_managed_postgresql() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .managed_postgresql_imports()
        .imports_abort_multipart_organization_managed_postgresql(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AbortManagedPostgresqlImportUploadRequestBody>(
                r#"{"bucket_name":"sample","object_key":"sample","upload_id":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/abort-multipart"]);
}

#[tokio::test]
async fn complete_upload() {
    let (client, requests) = mock(204, None, r#""#);
    client.managed_postgresql_imports().complete_upload("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CompleteManagedPostgresqlImportUploadRequestBody>(r#"{"bucket_name":"sample","object_key":"sample","parts":[{"e_tag":"sample","part_number":-2147483648}],"upload_id":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/complete-multipart"]);
}

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","compression":"none","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"tar","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Restoring","size_bytes":9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.managed_postgresql_imports().create_crd("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateManagedPostgresqlImportCrdRequestBody>(r#"{"bucket_name":"sample","format":"custom","managed_postgresql_user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_key":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/crd"]);
}

#[tokio::test]
async fn imports_prepare_upload_organization_managed_postgresql() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bucket_name":"sample","expires_at":"2024-03-15T10:30:45.123+02:00","file_name":"sample","object_key":"sample","upload":{"upload_type":"simple","upload_url":"sample"}}"#,
    );
    client
        .managed_postgresql_imports()
        .imports_prepare_upload_organization_managed_postgresql(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PrepareManagedPostgresqlImportUploadRequestBody>(
                r#"{"bucket_name":"sample","file_name":"sample","size_bytes":-9007199254740993}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/prepare-upload"]);
}
