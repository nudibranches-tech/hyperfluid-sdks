// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"datasets":[{"columns":[{"description":"sample","name":"sample","trino_type":"sample"}],"csv_delimiter":"sample","description":"sample","estimated_size_mb":2147483647,"id":"sample","license":"sample","name":"sample","provider":"sample","update_frequency":"sample","url":"sample"}]}"#,
    );
    client.open_data().retrieve_catalog().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/open-data/catalog"]);
}

#[tokio::test]
async fn list_connectors() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connectors":[{"category":"sample","description":"sample","params_schema":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"region":"sample","slug":"sample","title":"sample"}]}"#,
    );
    client.open_data().list_connectors().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/opendata/connectors"]
    );
}

#[tokio::test]
async fn create_ingestion() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":false,"type":"sample"}"#,
    );
    client.open_data().create_ingestion(decode::<hyperfluid::models::CreateConnectorIngestRequest>(r#"{"connector_slug":"sample","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","params":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"pipeline":{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","organization_slug":"sample"},"schema_name":"sample","table_name":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/opendata/ingestions"]
    );
}
