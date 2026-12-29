// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_flink_deployment_job() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"job_id":"sample","name":"sample","state":"sample","tasks":{"canceled":9007199254740993,"failed":9007199254740993,"finished":9007199254740993,"running":9007199254740993,"total":9007199254740993}}"#,
    );
    client
        .flink_jobs()
        .retrieve_flink_deployment_job("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job"]
    );
}

#[tokio::test]
async fn list_flink_deployment_job_checkpoints() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"counts":{"completed":-9007199254740993,"failed":-9007199254740993,"in_progress":9007199254740993,"restored":9007199254740993,"total":-9007199254740993},"history":[{"id":-9007199254740993,"is_savepoint":true,"status":"sample"}]}"#,
    );
    client
        .flink_jobs()
        .list_flink_deployment_job_checkpoints(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/checkpoints"]
    );
}

#[tokio::test]
async fn retrieve_flink_deployment_job_graph() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"edges":[{"ship_strategy":"sample","source":"sample","target":"sample"}],"vertices":[{"id":"sample","name":"sample","parallelism":9007199254740993,"records_in":9007199254740993,"records_out":9007199254740993,"status":"sample"}]}"#,
    );
    client
        .flink_jobs()
        .retrieve_flink_deployment_job_graph(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/graph"]
    );
}
