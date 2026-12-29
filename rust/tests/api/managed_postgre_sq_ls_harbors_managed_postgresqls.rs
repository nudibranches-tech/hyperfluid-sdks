// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":2147483647,"name":"sample","node_tier":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready_instances":123456789,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}]"#,
    );
    client
        .managed_postgre_sq_ls()
        .harbors()
        .managed_postgresqls()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls"]);
}

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":2147483647,"name":"sample","node_tier":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready_instances":123456789,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}"#,
    );
    client
        .managed_postgre_sq_ls()
        .harbors()
        .managed_postgresqls()
        .create_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateManagedPostgresqlCrdRequestBody>(
                r#"{"database_name":"sample","name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/crd"]);
}
