// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_dev_workstation_egress_flows() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"flows":[{"count":-9007199254740993,"destination":"sample","kind":"identity","last_seen":"2024-03-15T10:30:45.123+02:00","verdict":"forwarded"}],"window_secs":9007199254740993}"#,
    );
    client
        .dev_workstations_egress_flows()
        .list_dev_workstation_egress_flows(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/flows"]
    );
}
