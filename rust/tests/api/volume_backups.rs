// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_harbor_volume_backup_coverage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"claim_name":"sample","consecutive_failures":-2147483648,"in_flight":false,"point_count":-2147483648,"source_kind":"ContainerApp","source_name":"sample","workspace":false}]"#,
    );
    client
        .volume_backups()
        .list_organization_harbor_volume_backup_coverage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backup-coverage"]);
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}]"#,
    );
    client
        .volume_backups()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}"#,
    );
    client
        .volume_backups()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateVolumeBackupRequest>(r#"{"claim_name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}"#,
    );
    client
        .volume_backups()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups/name"]);
}

#[tokio::test]
async fn list_organization_harbor_volume_restores() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}]"#,
    );
    client
        .volume_backups()
        .list_organization_harbor_volume_restores(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores"]);
}

#[tokio::test]
async fn create_organization_harbor_volume_restore() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}"#,
    );
    client.volume_backups().create_organization_harbor_volume_restore("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateVolumeRestoreRequest>(r#"{"backup_name":"sample","consumer_kind":"DevWorkstation","consumer_name":"sample","mode":"NewClaim"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores"]);
}

#[tokio::test]
async fn retrieve_organization_harbor_volume_restore() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}"#,
    );
    client
        .volume_backups()
        .retrieve_organization_harbor_volume_restore(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name"]);
}

#[tokio::test]
async fn delete_organization_harbor_volume_restore() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .volume_backups()
        .delete_organization_harbor_volume_restore(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name"]);
}
