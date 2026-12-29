// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"templates":[{"comparator":"lt","default_for_seconds":2147483647,"description":"sample","id":"sample","panel_id":"sample","resource_kind":"github_runner_pool","title":"sample"}]}"#,
    );
    client
        .alert_rule_templates()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates"]
    );
}

#[tokio::test]
async fn instantiate() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"channel_ids":["00000000-0000-0000-0000-000000000000"],"comparator":"gt","created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"for_seconds":2147483647,"id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","panel_id":"sample","resource_kind":"hf_key_value_cache","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .alert_rule_templates()
        .instantiate(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "template_id",
            decode::<hyperfluid::models::InstantiateAlertRuleTemplateBody>(
                r#"{"resource_ref":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates/template_id/instantiate"]);
}
