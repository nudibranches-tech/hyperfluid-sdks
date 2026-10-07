// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_organization_trino_connectors() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"connector_kind":"sample","docs_url":"sample","family":"sample","params_schema":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"supports_managed_credentials":true}]"#,
    );
    client
        .trino_connectors()
        .list_organization_trino_connectors("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/trino/connectors"]
    );
}
