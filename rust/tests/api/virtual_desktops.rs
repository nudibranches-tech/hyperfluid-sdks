// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"clipboard":false,"file_transfer":false,"guest_username":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","open_sessions":2147483647,"ready":false,"transport":{"bluewarp_allowed":true,"bluewarp_available":true,"bluewarp_ready":true,"default":"bluewarp","rdp_allowed":true},"virtual_machine_id":"00000000-0000-0000-0000-000000000000"}]}"#,
    );
    client
        .virtual_desktops()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops"]);
}

#[tokio::test]
async fn create_organization_virtual_machine_bluewarp_session() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"expires_at":"2023-12-31T23:59:59.999-05:30","grants":["view"],"host_certificate_hashes":["sample"],"host_identity_sha256":"sample","lease_seconds":-9007199254740993,"output":{"fps":-123456789,"height":123456789,"width":2147483647},"relay_url":"sample","session_expires_at":"2024-03-15T10:30:45.123+02:00","session_id":"00000000-0000-0000-0000-000000000000","ticket":"sample","token":"sample"}"#,
    );
    client
        .virtual_desktops()
        .create_organization_virtual_machine_bluewarp_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::OpenVirtualDesktopBluewarpSessionBody>(
                r#"{"client":"native","key_algorithm":"Ed25519","key_thumbprint":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions"]);
}

#[tokio::test]
async fn renew_organization_virtual_machine_bluewarp_session() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"expires_at":"2023-12-31T23:59:59.999-05:30","grants":["view"],"token":"sample"}"#,
    );
    client
        .virtual_desktops()
        .renew_organization_virtual_machine_bluewarp_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew"]);
}

#[tokio::test]
async fn create_organization_virtual_machine_desktop_session() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"clipboard":false,"destination":"sample","expires_at":"2023-12-31T23:59:59.999-05:30","file_transfer":true,"gateway_url":"sample","password":"sample","session_expires_at":"2023-12-31T23:59:59.999-05:30","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","token":"sample","username":"sample"}"#,
    );
    client
        .virtual_desktops()
        .create_organization_virtual_machine_desktop_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-sessions"]);
}

#[tokio::test]
async fn update_organization_virtual_machine_desktop_transport() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .virtual_desktops()
        .update_organization_virtual_machine_desktop_transport(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetVirtualDesktopTransportBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-transport"]);
}
