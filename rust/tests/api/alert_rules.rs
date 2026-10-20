// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_organization_alerting_alertable_panels() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"panel_id":"sample","resource_kind":"postgres","title":"sample","unit":"count"}]"#,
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
