// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"at":"2024-03-15T10:30:45.123+02:00","choices":[{"approvals":[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"dropped":2147483647,"kept":["sample"],"pending":true,"proposed":[{"capability":"sample","kind":"sample","op":"sample"}],"state":"failed"}]"#,
    );
    client
        .yggdrasil()
        .changes()
        .instructions()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"at":"2024-03-15T10:30:45.123+02:00","by":"00000000-0000-0000-0000-000000000000","change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","choices":[{"approvals":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":2147483647}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"edits":-123456789,"id":"00000000-0000-0000-0000-000000000000","state":"needs_choice","task_keys":["sample"],"text":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .instructions()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::InstructRequest>(r#"{"text":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions"]);
}

#[tokio::test]
async fn choose() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"at":"2024-03-15T10:30:45.123+02:00","by":"00000000-0000-0000-0000-000000000000","change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","choices":[{"approvals":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":2147483647}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"edits":-123456789,"id":"00000000-0000-0000-0000-000000000000","state":"needs_choice","task_keys":["sample"],"text":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .yggdrasil()
        .changes()
        .instructions()
        .choose(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ChooseRequest>(r#"{"choice":-2147483648}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions/3fa85f64-5717-4562-b3fc-2c963f66afa6/choose"]);
}
