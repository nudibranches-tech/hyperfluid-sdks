// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .kafka_topics()
        .topics()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_topics()
        .topics()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateKafkaHfTopicRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_topics()
        .topics()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_topics()
        .topics()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_topics()
        .topics()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateKafkaHfTopicRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
