// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_data_docks() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"name":"sample","port":2147483647,"refresh_interval":-2147483648,"service_account_id":"sample","service_account_secret":"sample","slug":"sample","status":"Pending","token_issuer_endpoint":"sample"}]"#,
    );
    client
        .orgs()
        .list_data_docks(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks"]
    );
}

#[tokio::test]
async fn refresh_data_docks() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"message":"sample","refreshed_count":123456789,"total_count":-2147483648}"#,
    );
    client
        .orgs()
        .refresh_data_docks("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/refresh"]
    );
}
