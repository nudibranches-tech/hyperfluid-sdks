// this file is @generated
use crate::mock;

#[tokio::test]
async fn get_pipelines_stats() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"active":-9007199254740993,"by_type":[{"count":-9007199254740993,"type":"sample"}],"recent":[{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":false,"suspended":false,"type":"sample"}],"suspended":9007199254740993,"total":-9007199254740993}"#,
    );
    client
        .pipelines()
        .stats()
        .get_pipelines_stats(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats"]
    );
}

#[tokio::test]
async fn get_pipeline_stats() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"completed_runs":-9007199254740993,"failed_runs":9007199254740993,"total_failures":9007199254740993,"total_runs":-9007199254740993}"#,
    );
    client
        .pipelines()
        .stats()
        .get_pipeline_stats(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats"]);
}
