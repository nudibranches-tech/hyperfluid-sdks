// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_organization_alerting_events() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"fired_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resource_id":"sample","resource_name":"sample","severity":"sample","signal":"sample","status":"sample","value_pct":0.1}]"#,
    );
    client
        .alerting_settings()
        .list_organization_alerting_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/events"]
    );
}
