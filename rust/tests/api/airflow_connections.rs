// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_organization_airflow_foreign_connections() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connections":[{"conn_id":"sample","conn_type":"sample","reachability":"disabled_by_rule"}],"truncated":false}"#,
    );
    client
        .airflow_connections()
        .list_organization_airflow_foreign_connections(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/foreign-connections"]);
}
