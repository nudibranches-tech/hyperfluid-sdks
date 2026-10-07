// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}]"#,
    );
    client.workstation_templates().list().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/workstation-templates"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}"#,
    );
    client.workstation_templates().create(decode::<hyperfluid::models::CreateWorkstationTemplateRequest>(r#"{"baseImage":"sample","displayName":"sample","organizationId":"00000000-0000-0000-0000-000000000000","scope":"user","version":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/workstation-templates"]
    );
}

#[tokio::test]
async fn list_vetted_bases() {
    let (client, requests) = mock(200, Some("application/json"), r#"[{"image":"sample"}]"#);
    client
        .workstation_templates()
        .list_vetted_bases()
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/workstation-templates/vetted-bases"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}"#,
    );
    client
        .workstation_templates()
        .retrieve("name")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/workstation-templates/name"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"baseImage":"sample","displayName":"sample","name":"sample","scope":"user","tooling":[{"manager":"sample","name":"sample"}],"version":"sample"}"#,
    );
    client
        .workstation_templates()
        .update(
            "name",
            decode::<hyperfluid::models::UpdateWorkstationTemplateRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/workstation-templates/name"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client.workstation_templates().delete("name").await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/workstation-templates/name"]
    );
}
