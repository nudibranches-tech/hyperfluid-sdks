// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .releases()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn approve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_approve":["00000000-0000-0000-0000-000000000000"],"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":-9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}],"subject_hash":"sample","unmet":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}]}"#,
    );
    client.yggdrasil().releases().approve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::ApproveChangeRequest>(r#"{"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/approvals"]);
}

#[tokio::test]
async fn list_rules() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_approve":["00000000-0000-0000-0000-000000000000"],"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":-9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}],"subject_hash":"sample","unmet":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}]}"#,
    );
    client
        .yggdrasil()
        .releases()
        .list_rules(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/rules"]);
}

#[tokio::test]
async fn sign_off() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}"#,
    );
    client
        .yggdrasil()
        .releases()
        .sign_off(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SignOffRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/sign-off"]);
}
