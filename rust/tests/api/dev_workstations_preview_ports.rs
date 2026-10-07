// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_dev_workstation_ports() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ports":[{"declared":false,"detected":false,"port":2147483647}],"skipped":[{"port":-123456789,"reason":"sample"}]}"#,
    );
    client
        .dev_workstations_preview_ports()
        .list_dev_workstation_ports("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports"]
    );
}
