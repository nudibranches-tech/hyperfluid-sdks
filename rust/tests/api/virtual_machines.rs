// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"cpu":"sample","created_at":"2024-03-15T10:30:45.123+02:00","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingStart","volume_name":"sample"}],"harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":-123456789,"name":"sample"}],"service_state":"ApplyFailed"},"organization_id":"00000000-0000-0000-0000-000000000000","running":true,"slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .virtual_machines()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines"]);
}

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.virtual_machines().create_crd("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateVirtualMachineCrdRequestBody>(r#"{"cpu":"sample","disk":"sample","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/crd"]);
}

#[tokio::test]
async fn retrieve_image_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"sources":[{"images":[{"description":"sample","key":"sample"}],"name":"sample"}]}"#,
    );
    client
        .virtual_machines()
        .retrieve_image_catalog(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/image-catalog"]);
}

#[tokio::test]
async fn list_tags() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"tags":["sample"]}"#);
    client
        .virtual_machines()
        .list_tags(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/tags"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .virtual_machines()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .virtual_machines()
        .delete_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn update_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .virtual_machines()
        .update_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PatchVirtualMachineCrdRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]);
}

#[tokio::test]
async fn retrieve_media_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"sources":[{"images":[{"description":"sample","key":"sample"}],"name":"sample"}]}"#,
    );
    client
        .virtual_machines()
        .retrieve_media_catalog(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/media-catalog"]);
}

#[tokio::test]
async fn delete_pending_changes() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .virtual_machines()
        .delete_pending_changes(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/pending-changes"]);
}

#[tokio::test]
async fn restart() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"restart_request":"sample"}"#,
    );
    client
        .virtual_machines()
        .restart(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/restart"]);
}

#[tokio::test]
async fn root_disk_release() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"volume_name":"sample"}"#);
    client
        .virtual_machines()
        .root_disk_release(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ReleaseRootDiskRequestBody>(r#"{"volume_name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/root-disk/release"]);
}
