// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_dev_workstations() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}]"#,
    );
    client
        .dev_workstations()
        .list_dev_workstations()
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/workstations"]);
}

#[tokio::test]
async fn create_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}"#,
    );
    client.dev_workstations().create_dev_workstation(decode::<hyperfluid::models::CreateDevWorkstationRequest>(r#"{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","repo_url":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations"]);
}

#[tokio::test]
async fn retrieve_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}"#,
    );
    client
        .dev_workstations()
        .retrieve_dev_workstation("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_dev_workstation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations()
        .delete_dev_workstation("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}"#,
    );
    client
        .dev_workstations()
        .update_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateDevWorkstationRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn retrieve_dev_workstation_egress() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_fqdns":["sample"],"network":{"allowlists":["sample"],"egress_profile":"sample","extra_fqdns":["sample"],"llm_providers":["sample"]},"pending":false}"#,
    );
    client
        .dev_workstations()
        .retrieve_dev_workstation_egress("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"]
    );
}

#[tokio::test]
async fn update_dev_workstation_network() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_fqdns":["sample"],"network":{"allowlists":["sample"],"egress_profile":"sample","extra_fqdns":["sample"],"llm_providers":["sample"]},"pending":false}"#,
    );
    client
        .dev_workstations()
        .update_dev_workstation_network(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateDevWorkstationNetworkRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/network"]
    );
}

#[tokio::test]
async fn list_dev_workstation_skill_registries() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"skill_registries":[{"name":"sample"}]}"#,
    );
    client
        .dev_workstations()
        .list_dev_workstation_skill_registries(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"]
    );
}

#[tokio::test]
async fn update_dev_workstation_skill_registries() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"skill_registries":[{"name":"sample"}]}"#,
    );
    client
        .dev_workstations()
        .update_dev_workstation_skill_registries(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateWorkstationSkillRegistriesRequest>(
                r#"{"skill_registries":[{"name":"sample"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"]
    );
}

#[tokio::test]
async fn list_dev_workstation_terminals() {
    let (client, requests) = mock(200, Some("application/json"), r#"["sample"]"#);
    client
        .dev_workstations()
        .list_dev_workstation_terminals("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals"]
    );
}

#[tokio::test]
async fn delete_dev_workstation_terminal() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations()
        .delete_dev_workstation_terminal(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"]
    );
}

#[tokio::test]
async fn update_dev_workstation_terminal() {
    let (client, requests) = mock(200, Some("application/json"), r#"["sample"]"#);
    client
        .dev_workstations()
        .update_dev_workstation_terminal(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::RenameTerminalRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"]
    );
}
