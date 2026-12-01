// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"clipboard":false,"file_transfer":false,"guest_username":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","open_sessions":2147483647,"ready":false,"virtual_machine_id":"00000000-0000-0000-0000-000000000000"}]}"#,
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
