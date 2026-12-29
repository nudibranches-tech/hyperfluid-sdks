// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"session_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .flink_sql()
        .sessions()
        .create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions"]
    );
}

#[tokio::test]
async fn close() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .flink_sql()
        .sessions()
        .close(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_operation_results() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"columns":[{"data_type":"sample","name":"sample"}],"end_of_stream":true,"rows":[[{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}]],"truncated":false}"#,
    );
    client
        .flink_sql()
        .sessions()
        .list_operation_results(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/results"]);
}

#[tokio::test]
async fn create_statement() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"operation_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .flink_sql()
        .sessions()
        .create_statement(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ExecuteFlinkSqlStatementRequest>(
                r#"{"statement":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/statements"]);
}
