// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","name":"sample","port":-123456789,"refresh_interval":123456789,"slug":"sample","status":"Online"}"#,
    );
    client.data_docks().create_crd(decode::<hyperfluid::models::CreateDataDockRequestBody>(r#"{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/data-docks/crd"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","name":"sample","port":-123456789,"refresh_interval":123456789,"slug":"sample","status":"Online"}"#,
    );
    client
        .data_docks()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateDataDockRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn retrieve_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"catalogs":[{"catalog_name":"sample","schemas":[{"schema_name":"sample","tables":[{"catalog_name":"sample","columns":[{"data_type":"Timestamp","name":"sample"}],"schema_name":"sample","table_name":"sample"}]}]}]}"#,
    );
    client
        .data_docks()
        .retrieve_catalog("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog"]
    );
}

#[tokio::test]
async fn refresh_catalog() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .data_docks()
        .refresh_catalog("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog/refresh"]
    );
}

#[tokio::test]
async fn delete_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .data_docks()
        .delete_crd("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]
    );
}

#[tokio::test]
async fn sleep() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .data_docks()
        .sleep("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/sleep"]
    );
}

#[tokio::test]
async fn wake_up() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .data_docks()
        .wake_up("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake-up"]
    );
}
