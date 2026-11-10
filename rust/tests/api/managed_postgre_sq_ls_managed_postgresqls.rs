// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":2147483647,"name":"sample","node_tier":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready_instances":-2147483648,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}"#,
    );
    client
        .managed_postgre_sq_ls()
        .managed_postgresqls()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn retrieve_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"enable_superuser_access":false,"engine":"sample","expose_to_internet":false,"has_backup":true,"has_backup_target":false,"has_pooler":true,"instances":-123456789,"platform_placed":false,"storage_size":"sample","version":"sample"}"#,
    );
    client
        .managed_postgre_sq_ls()
        .managed_postgresqls()
        .retrieve_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn delete_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .managed_postgre_sq_ls()
        .managed_postgresqls()
        .delete_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn update_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .managed_postgre_sq_ls()
        .managed_postgresqls()
        .update_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PatchManagedPostgresqlCrdRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn list_logs() {
    let (client, requests) = mock(200, Some("text/event-stream"), "data: sample\n\n");
    let mut stream = client
        .managed_postgre_sq_ls()
        .managed_postgresqls()
        .list_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    while let Some(event) = stream.next().await {
        event.unwrap();
    }
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}
