// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_alerting_alertable_panels() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"panel_id":"sample","resource_kind":"kafka","title":"sample","unit":"count"}]"#,
    );
    client
        .alert_rules()
        .list_organization_alerting_alertable_panels(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/alertable-panels"]);
}

#[tokio::test]
async fn list_organization_alerting_rules() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .alert_rules()
        .list_organization_alerting_rules("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"]
    );
}

#[tokio::test]
async fn create_organization_alerting_rule() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.alert_rules().create_organization_alerting_rule("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::AlertRuleBody>(r#"{"comparator":"lt","panel_id":"sample","resource_kind":"container_app","resource_name":"sample","resource_ref":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"]
    );
}

#[tokio::test]
async fn update_organization_alerting_rule() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.alert_rules().update_organization_alerting_rule("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::AlertRuleBody>(r#"{"comparator":"lt","panel_id":"sample","resource_kind":"container_app","resource_name":"sample","resource_ref":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_alerting_rule() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .alert_rules()
        .delete_organization_alerting_rule(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
