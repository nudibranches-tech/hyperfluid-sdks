// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn attach() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .virtual_machines()
        .disks()
        .attach(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AttachVirtualMachineDiskRequestBody>(
                r#"{"serial":"sample","volume_name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks"]);
}

#[tokio::test]
async fn detach() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .virtual_machines()
        .disks()
        .detach(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "volume_name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks/volume_name"]);
}
