// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_events() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"events":[{"ts":"sample"}],"range":"sample","start":-9007199254740993}"#,
    );
    client
        .monitoring()
        .bifrost()
        .list_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/events"]);
}

#[tokio::test]
async fn retrieve_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"distinct_principals":-9007199254740993,"distinct_tables":9007199254740993,"end":-9007199254740993,"error_rate":-0.000123456789,"range":"sample","start":-9007199254740993,"total_queries":-9007199254740993}"#,
    );
    client
        .monitoring()
        .bifrost()
        .retrieve_overview(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/overview"]);
}
