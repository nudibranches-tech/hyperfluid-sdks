// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_accesses()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_accesses()
        .delete("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_accesses()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateKafkaHfAccessRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn list_kafka_service_accesses() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","full_access":true,"grants":[{"name":"sample","operations":["write"],"pattern_type":"prefixed","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"deleting","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .kafka_accesses()
        .list_kafka_service_accesses(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses"]
    );
}

#[tokio::test]
async fn create_kafka_service_access() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_accesses()
        .create_kafka_service_access(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateKafkaHfAccessRequest>(
                r#"{"client_id":"00000000-0000-0000-0000-000000000000","name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses"]
    );
}
