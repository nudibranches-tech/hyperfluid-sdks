// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_kafka_service_broker() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"brokers":[{"host":"sample","id":-2147483648,"port":2147483647}],"partition_count":9007199254740993,"reachability":"unreachable","topic_count":9007199254740993}"#,
    );
    client
        .kafka_topics()
        .retrieve_kafka_service_broker("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/broker"]
    );
}
