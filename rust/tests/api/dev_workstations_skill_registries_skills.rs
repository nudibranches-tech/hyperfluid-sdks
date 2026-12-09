// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"content":"sample","files":[{"content":"sample","path":"sample"}],"name":"sample"}"#,
    );
    client
        .dev_workstations_skill_registries()
        .skills()
        .create(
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
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_skill_registries()
        .skills()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"content":"sample","files":[{"content":"sample","path":"sample"}],"name":"sample"}"#,
    );
    client
        .dev_workstations_skill_registries()
        .skills()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateSkillRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries/3fa85f64-5717-4562-b3fc-2c963f66afa6/skills/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
