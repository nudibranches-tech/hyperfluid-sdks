// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"broker_replicas":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","min_insync_replicas":-2147483648,"name":"sample","replication_factor":2147483647,"schema_registry_enabled":true,"slug":"sample","status":"sample","storage_size_gb":2147483647,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_services()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_kafka_hf_service() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_services()
        .delete_kafka_hf_service("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"broker_replicas":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","min_insync_replicas":-2147483648,"name":"sample","replication_factor":2147483647,"schema_registry_enabled":true,"slug":"sample","status":"sample","storage_size_gb":2147483647,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_services()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateKafkaHfServiceRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn retrieve_last_bundle() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    assert_eq!(
        &client
            .kafka_services()
            .retrieve_last_bundle("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
            .await
            .unwrap()
            .bytes()
            .await
            .unwrap()[..],
        r#"sample"#.as_bytes()
    );
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/last-bundle"]
    );
}

#[tokio::test]
async fn retrieve_metadata() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .kafka_services()
        .retrieve_metadata("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metadata"]
    );
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"broker_replicas":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","min_insync_replicas":-2147483648,"name":"sample","replication_factor":2147483647,"schema_registry_enabled":true,"slug":"sample","status":"sample","storage_size_gb":2147483647,"updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .kafka_services()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"broker_replicas":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","min_insync_replicas":-2147483648,"name":"sample","replication_factor":2147483647,"schema_registry_enabled":true,"slug":"sample","status":"sample","storage_size_gb":2147483647,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_services()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateKafkaHfServiceRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"]);
}

#[tokio::test]
async fn delete_kafka_hf_service_by_harbor() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_services()
        .delete_kafka_hf_service_by_harbor(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
