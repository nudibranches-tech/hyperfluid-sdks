// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"state":"sample"}"#);
    client
        .kafka_services()
        .rebalance()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"state":"sample"}"#);
    client
        .kafka_services()
        .rebalance()
        .create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance"]
    );
}

#[tokio::test]
async fn approve() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"state":"sample"}"#);
    client
        .kafka_services()
        .rebalance()
        .approve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ApproveKafkaRebalanceRequest>(
                r#"{"request_id":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance/approve"]
    );
}
