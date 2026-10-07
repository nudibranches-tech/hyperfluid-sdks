// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_dev_harbor_skill_registries() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"auto_attach":false,"has_root_doc":true,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"harbor","skill_count":9007199254740993}]"#,
    );
    client
        .dev_workstations_skill_registries()
        .list_dev_harbor_skill_registries("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"]
    );
}

#[tokio::test]
async fn create_dev_harbor_skill_registry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}"#,
    );
    client
        .dev_workstations_skill_registries()
        .create_dev_harbor_skill_registry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateSkillRegistryRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"]
    );
}

#[tokio::test]
async fn retrieve_dev_harbor_skill_registry_platform() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}"#,
    );
    client
        .dev_workstations_skill_registries()
        .retrieve_dev_harbor_skill_registry_platform(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/platform/name"]);
}

#[tokio::test]
async fn retrieve_dev_harbor_skill_registry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}"#,
    );
    client
        .dev_workstations_skill_registries()
        .retrieve_dev_harbor_skill_registry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_dev_harbor_skill_registry() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_skill_registries()
        .delete_dev_harbor_skill_registry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_dev_harbor_skill_registry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"auto_attach":false,"name":"sample","read_only":false,"revision":9007199254740993,"scope":"platform","skills":[{"content":"sample","name":"sample"}]}"#,
    );
    client
        .dev_workstations_skill_registries()
        .update_dev_harbor_skill_registry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateSkillRegistryRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn create_dev_harbor_skill_registry_skill() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"content":"sample","name":"sample"}"#,
    );
    client
        .dev_workstations_skill_registries()
        .create_dev_harbor_skill_registry_skill(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateSkillRequest>(
                r#"{"content":"sample","name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills"]);
}

#[tokio::test]
async fn delete_dev_harbor_skill_registry_skill() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_skill_registries()
        .delete_dev_harbor_skill_registry_skill(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_dev_harbor_skill_registry_skill() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"content":"sample","name":"sample"}"#,
    );
    client
        .dev_workstations_skill_registries()
        .update_dev_harbor_skill_registry_skill(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateSkillRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
