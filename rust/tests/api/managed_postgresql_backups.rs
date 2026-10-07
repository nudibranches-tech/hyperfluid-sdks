// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .managed_postgresql_backups()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn retrieve_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cluster_name":"sample","method":"sample"}"#,
    );
    client
        .managed_postgresql_backups()
        .retrieve_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn delete_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .managed_postgresql_backups()
        .delete_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn list_organization_managed_postgresql_backups() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .managed_postgresql_backups()
        .list_organization_managed_postgresql_backups(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/backups"]);
}

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .managed_postgresql_backups()
        .create_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateManagedPostgresqlBackupCrdRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/backups/crd"]);
}
