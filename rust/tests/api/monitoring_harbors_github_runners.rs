// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_egress_flows() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"flows":[{"count":-9007199254740993,"destination":"sample","kind":"identity","last_seen":"2024-03-15T10:30:45.123+02:00","verdict":"forwarded"}],"resource_id":"sample","resource_type":"sample","window_secs":9007199254740993}"#,
    );
    client
        .monitoring()
        .harbors()
        .github_runners()
        .list_egress_flows(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/egress-flows"]);
}

#[tokio::test]
async fn list_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"30m","resource_id":"sample","resource_type":"sample","sources":[{"hits":-9007199254740993}],"start":9007199254740993,"truncated":false}"#,
    );
    client
        .monitoring()
        .harbors()
        .github_runners()
        .list_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/logs"]);
}

#[tokio::test]
async fn list_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .harbors()
        .github_runners()
        .list_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/metrics"]);
}
