// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_kafka_service_consumer_groups() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"group_id":"sample","members":-2147483648,"state":"sample","topics":["sample"]}],"limit":9007199254740993,"page":-9007199254740993,"reachability":"unreachable","total":-9007199254740993}"#,
    );
    client
        .kafka_consumer_groups()
        .list_kafka_service_consumer_groups(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups"]
    );
}

#[tokio::test]
async fn retrieve_kafka_service_consumer_group() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"group_id":"sample","members":[{"assignments":[{"partition":2147483647,"topic":"sample"}],"client_id":"sample","host":"sample","member_id":"sample"}],"offsets":[{"end_offset":-9007199254740993,"partition":-123456789,"topic":"sample"}],"protocol":"sample","state":"sample"}"#,
    );
    client
        .kafka_consumer_groups()
        .retrieve_kafka_service_consumer_group(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "group_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id"]);
}

#[tokio::test]
async fn delete_kafka_service_consumer_group() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_consumer_groups()
        .delete_kafka_service_consumer_group(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "group_id",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id"]);
}

#[tokio::test]
async fn offsets_reset_kafka_service_consumer_group() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"dry_run":false,"offsets":[{"new_offset":-9007199254740993,"partition":-123456789,"topic":"sample"}]}"#,
    );
    client
        .kafka_consumer_groups()
        .offsets_reset_kafka_service_consumer_group(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "group_id",
            decode::<hyperfluid::models::ResetKafkaConsumerGroupOffsetsRequest>(
                r#"{"dry_run":false,"target":{"kind":"latest"},"topics":[{"topic":"sample"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id/offsets/reset"]);
}
