// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}]"#,
    );
    client
        .yggdrasil()
        .approval_rules()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}"#,
    );
    client.yggdrasil().approval_rules().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::RuleDraft>(r#"{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"reason":"sample","when":{"type":"external"}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules"]);
}

#[tokio::test]
async fn evaluate() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":9007199254740993,"resources":[{"id":"sample","kind":"bucket"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}]}"#,
    );
    client
        .yggdrasil()
        .approval_rules()
        .evaluate(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::EvaluateRulesRequest>(
                r#"{"from":"draft","spec":{"capabilities":[{"slug":"sample","title":"sample"}]}}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/evaluate"]);
}

#[tokio::test]
async fn list_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"deleted","at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_id":"00000000-0000-0000-0000-000000000000","version":123456789}]"#,
    );
    client
        .yggdrasil()
        .approval_rules()
        .list_history(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/history"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}"#,
    );
    client.yggdrasil().approval_rules().update("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::UpdateRuleRequest>(r#"{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"reason":"sample","when":{"type":"external"},"version":-2147483648}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .yggdrasil()
        .approval_rules()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
