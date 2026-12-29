// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_kafka_service_live_topic_message() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"offset":-9007199254740993,"partition":123456789,"timestamp_ms":-9007199254740993}"#,
    );
    client
        .kafka_messages()
        .create_kafka_service_live_topic_message(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "topic_name",
            decode::<hyperfluid::models::ProduceKafkaMessageRequest>(
                r#"{"value":"sample","value_encoding":"json"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/messages"]);
}
