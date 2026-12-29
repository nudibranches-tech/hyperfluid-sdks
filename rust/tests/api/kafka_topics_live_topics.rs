// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"drift":"unmanaged","internal":false,"name":"sample","partitions":-2147483648,"replication_factor":123456789}],"limit":9007199254740993,"page":-9007199254740993,"reachability":"unreachable","total":-9007199254740993}"#,
    );
    client
        .kafka_topics()
        .live_topics()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics"]
    );
}

#[tokio::test]
async fn adopt() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .kafka_topics()
        .live_topics()
        .adopt(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "topic_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/adopt"]);
}

#[tokio::test]
async fn list_configs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"configs":[{"name":"sample","read_only":false,"sensitive":true,"source":"sample"}]}"#,
    );
    client
        .kafka_topics()
        .live_topics()
        .list_configs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "topic_name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/configs"]);
}
