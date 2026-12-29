// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_kafka_service_live_topic_schemas() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .kafka_schemas()
        .list_kafka_service_live_topic_schemas(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "topic_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/schemas"]);
}
