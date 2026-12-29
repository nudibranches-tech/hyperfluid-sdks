// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_replication()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_replication()
        .delete("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_replication()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateKafkaHfReplicationRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":123456789,"state":"sample"}]}],"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"running","source_kafka_service_id":"00000000-0000-0000-0000-000000000000","target_kafka_service_id":"00000000-0000-0000-0000-000000000000","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .kafka_replication()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.kafka_replication().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateKafkaHfReplicationRequest>(r#"{"name":"sample","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications"]);
}
