// this file is @generated
use crate::mock;

#[tokio::test]
async fn get_audit_log_handler() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"actor_kind":"unknown","columns_accessed":["sample"],"event_type":"sample","id":"sample","kind":"event","oauth_id":"sample","resources":["sample"],"timestamp":"2023-12-31T23:59:59.999-05:30"}],"meta":{"current_page":-123456789,"first_page":-123456789,"first_page_url":"sample","last_page":123456789,"last_page_url":"sample","next_page":123456789,"per_page":2147483647,"total":123456789}}"#,
    );
    client
        .audit_logs()
        .get_audit_log_handler(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log"]
    );
}

#[tokio::test]
async fn retrieve_freshness() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .audit_logs()
        .retrieve_freshness("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/freshness"]
    );
}

#[tokio::test]
async fn retrieve_live() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"actor_kind":"service_account","created_at":"2023-12-31T23:59:59.999-05:30","event":{"type":"data_dock_opa_evaluation","data":{"decision_id":"sample","labels":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"path":"sample","requested_by":"sample","timestamp":"sample"}},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","oauth_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","original_timestamp":"2024-03-15T10:30:45.123+02:00"}]}"#,
    );
    client
        .audit_logs()
        .retrieve_live(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/live"]
    );
}

#[tokio::test]
async fn list_security_decisions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"logs":[{"decision":"sample","evaluated_switches":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"operation":"sample","resource_path":"sample","resource_type":"sample","user_context":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"user_id":"sample"}]}"#,
    );
    client
        .audit_logs()
        .list_security_decisions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-logs/security-decisions"]
    );
}
