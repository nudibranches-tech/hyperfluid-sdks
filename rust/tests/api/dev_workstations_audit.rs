// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_dev_workstation_audit() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"agent_requests_recorded":false,"file_access_recorded":true,"preview_posture":"record","recording":true,"terminal_commands_recorded":true}"#,
    );
    client
        .dev_workstations_audit()
        .retrieve_dev_workstation_audit("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit"]
    );
}

#[tokio::test]
async fn list_dev_workstation_audit_transcript() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"actor":"00000000-0000-0000-0000-000000000000","event":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"id":"00000000-0000-0000-0000-000000000000","recorded_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .dev_workstations_audit()
        .list_dev_workstation_audit_transcript(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit/transcript"]
    );
}
