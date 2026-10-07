// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"by_catalog":{"alpha":["sample"]},"by_data_dock":{"alpha":["sample"]},"by_schema":{"alpha":["sample"]},"data_dock_counts":{"alpha":123456789},"last_updated":"2023-12-31T23:59:59.999-05:30","search_index":{"alpha":["sample"]},"tables":{"alpha":{"catalog_name":"sample","column_count":2147483647,"columns":[{"data_type":"sample","name":"sample"}],"data_dock_host":"sample","data_dock_id":"sample","data_dock_name":"sample","data_dock_port":-123456789,"data_dock_type":"sample","id":"sample","schema_name":"sample","status":"sample","table_name":"sample"}},"total_count":123456789}"#,
    );
    client.unified_catalog().retrieve(None).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/unified-catalog"]);
}
