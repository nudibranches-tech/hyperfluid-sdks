// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"collector":{"lost_events":-9007199254740993,"refused_edges":9007199254740993,"state":"healthy","uncovered_secs":-9007199254740993},"edges":[{"cuttable":false,"destination":"sample","direction":"internal","first_seen":"2024-03-15T10:30:45.123+02:00","flow_count":9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_seen":"2024-03-15T10:30:45.123+02:00","protocol":"ICMP","source":"sample","verdict":"dropped"}],"nodes":[{"anonymous":false,"id":"sample","kind":"platform","label":"sample"}],"since":"2024-03-15T10:30:45.123+02:00","truncated":false}"#,
    );
    client
        .network_map()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map"]);
}
