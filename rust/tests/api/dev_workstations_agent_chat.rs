// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_dev_workstation_agent_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"default_system_prompt":"sample","description":"sample","id":"sample","layout":"sample","name":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_catalog("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_files() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"name":"sample","path":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_files(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_models() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"sample","label":"sample","provider":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_models("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_modes() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"description":"sample","mode":"sample","name":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_modes("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_permissions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"sample","id":"sample","resources":["sample"],"session_id":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_permissions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions"]
    );
}
