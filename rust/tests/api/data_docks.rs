// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}"#,
    );
    client.data_docks().create_crd(decode::<hyperfluid::models::CreateDataDockRequestBody>(r#"{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/data-docks/crd"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}"#,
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
