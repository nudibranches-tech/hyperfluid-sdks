// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":-2147483648,"state":"sample"}],"updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .stream_connectors()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.stream_connectors().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateStreamConnectorRequest>(r#"{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors"]);
}

#[tokio::test]
async fn list_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"config_schema":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"default_tasks_max":123456789,"direction":"sink","display_name":"sample","external_endpoint":false,"kind":"sample","license":"sample","max_tasks_max":123456789,"plugin_version":"sample"}]"#,
    );
    client
        .stream_connectors()
        .list_catalog("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors/catalog"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .stream_connectors()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .stream_connectors()
        .delete("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .stream_connectors()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateStreamConnectorRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn create_action() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .stream_connectors()
        .create_action(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::StreamConnectorActionRequest>(r#"{"action":"pause"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6/actions"]
    );
}
