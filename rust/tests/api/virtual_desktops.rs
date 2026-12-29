// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"clipboard":false,"file_transfer":true,"guest_username":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","open_sessions":-2147483648,"ready":false,"transport":{"bluewarp_ready":false,"restart_required":true},"virtual_machine_id":"00000000-0000-0000-0000-000000000000"}]}"#,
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
        r#"{"channels":{"audio":{"in":"not_on_this_desktop","out":"off_by_organization"},"clipboard":{"from_desktop":"allowed","to_desktop":"not_on_this_desktop"},"display":{"resize":"next_session"},"drive":{"read":"off_while_recording","write":"off_while_recording"},"file":{"from_desktop":"off_while_recording","to_desktop":"next_session"}},"expires_at":"2024-03-15T10:30:45.123+02:00","grants":["audio_in"],"host_certificate_hashes":["sample"],"host_identity_sha256":"sample","lease_seconds":9007199254740993,"output":{"fps":2147483647,"height":2147483647,"width":123456789},"relay_url":"sample","session_expires_at":"2023-12-31T23:59:59.999-05:30","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ticket":"sample","token":"sample"}"#,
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
        r#"{"channels":{"audio":{"in":"not_on_this_desktop","out":"off_by_organization"},"clipboard":{"from_desktop":"allowed","to_desktop":"not_on_this_desktop"},"display":{"resize":"next_session"},"drive":{"read":"off_while_recording","write":"off_while_recording"},"file":{"from_desktop":"off_while_recording","to_desktop":"next_session"}},"expires_at":"2024-03-15T10:30:45.123+02:00","grants":["audio_in"],"token":"sample"}"#,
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
async fn update_organization_virtual_machine_desktop_channels() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"clipboard":false,"file_transfer":false,"guest_username":"sample","owner_is_member":false,"owner_user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready":false}"#,
    );
    client
        .virtual_desktops()
        .update_organization_virtual_machine_desktop_channels(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::OptOutOfDesktopChannelsBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop/channels"]);
}
