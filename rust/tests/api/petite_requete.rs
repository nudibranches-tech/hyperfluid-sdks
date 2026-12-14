// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_harbor_tiny_query_analytics_slow_queries() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","status":"sample","user_id":"00000000-0000-0000-0000-000000000000"}]"#,
    );
    client
        .petite_requete()
        .list_harbor_tiny_query_analytics_slow_queries(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/slow-queries"]);
}

#[tokio::test]
async fn retrieve_harbor_tiny_query_analytics_summary() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"failed_queries":-9007199254740993,"success_rate":-0.000123456789,"successful_queries":9007199254740993,"total_queries":9007199254740993}"#,
    );
    client
        .petite_requete()
        .retrieve_harbor_tiny_query_analytics_summary(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/summary"]
    );
}

#[tokio::test]
async fn list_harbor_tiny_query_analytics_trends() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"granularity":"sample","points":[{"bucket":"2023-12-31T23:59:59.999-05:30","failed_count":-9007199254740993,"query_count":9007199254740993}]}"#,
    );
    client
        .petite_requete()
        .list_harbor_tiny_query_analytics_trends(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/trends"]
    );
}

#[tokio::test]
async fn list_harbor_tiny_query_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","sql_text":"sample","status":"sample","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .petite_requete()
        .list_harbor_tiny_query_history(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/history"]
    );
}

#[tokio::test]
async fn list_harbor_tiny_query_limits() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"default_timeout_seconds":-9007199254740993,"max_timeout_seconds":9007199254740993,"min_timeout_seconds":-9007199254740993}"#,
    );
    client
        .petite_requete()
        .list_harbor_tiny_query_limits("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/limits"]
    );
}

#[tokio::test]
async fn list_harbor_tiny_query_queries() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .petite_requete()
        .list_harbor_tiny_query_queries(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries"]
    );
}

#[tokio::test]
async fn list_harbor_tiny_query_queries_tags() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"tags":["sample"]}"#);
    client
        .petite_requete()
        .list_harbor_tiny_query_queries_tags(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries/tags"]
    );
}

#[tokio::test]
async fn tiny_query_copilot_generate() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"model":"sample","sql":"sample","statement_type":"sample"}"#,
    );
    client
        .petite_requete()
        .tiny_query_copilot_generate(decode::<hyperfluid::models::SqlCopilotRequest>(
            r#"{"data_dock_id":"00000000-0000-0000-0000-000000000000"}"#,
        ))
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/tiny-query/copilot/generate"]
    );
}

#[tokio::test]
async fn tiny_query_execute() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"columns":[{"data_type":"sample","name":"sample"}],"execution_time_ms":9007199254740993,"has_more":false,"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":9007199254740993}"#,
    );
    client
        .petite_requete()
        .tiny_query_execute(decode::<hyperfluid::models::ExecuteRequest>(
            r#"{"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample"}"#,
        ))
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/tiny-query/execute"]
    );
}

#[tokio::test]
async fn retrieve_tiny_query_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","status":"sample","user_id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client
        .petite_requete()
        .retrieve_tiny_query_history("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn cancel_tiny_query_history() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .petite_requete()
        .cancel_tiny_query_history("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"]
    );
}

#[tokio::test]
async fn create_tiny_query_query() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}"#,
    );
    client.petite_requete().create_tiny_query_query(decode::<hyperfluid::models::CreateSavedQueryRequest>(r#"{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","title":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/tiny-query/queries"]
    );
}

#[tokio::test]
async fn retrieve_tiny_query_query() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}"#,
    );
    client
        .petite_requete()
        .retrieve_tiny_query_query("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn update_tiny_query_query() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}"#,
    );
    client
        .petite_requete()
        .update_tiny_query_query(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateSavedQueryRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_tiny_query_query() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .petite_requete()
        .delete_tiny_query_query("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn run_tiny_query_query() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"columns":[{"data_type":"sample","name":"sample"}],"execution_time_ms":9007199254740993,"has_more":false,"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":9007199254740993}"#,
    );
    client
        .petite_requete()
        .run_tiny_query_query("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6/run"]
    );
}

#[tokio::test]
async fn retrieve_tiny_query_result() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"has_more":false,"rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":-9007199254740993}"#,
    );
    client
        .petite_requete()
        .retrieve_tiny_query_result(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/tiny-query/results/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn create_tiny_query_run() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"completed"}"#,
    );
    client
        .petite_requete()
        .create_tiny_query_run(decode::<hyperfluid::models::ExecuteRequest>(
            r#"{"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample"}"#,
        ))
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/tiny-query/runs"]);
}

#[tokio::test]
async fn retrieve_tiny_query_run() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"completed"}"#,
    );
    client
        .petite_requete()
        .retrieve_tiny_query_run(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/tiny-query/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn retrieve_tiny_query_schema() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"catalogs":[{"catalog_name":"sample","schemas":[{"schema_name":"sample","tables":[{"catalog_name":"sample","columns":[{"data_type":"Timestamp","name":"sample"}],"schema_name":"sample","table_name":"sample"}]}]}]}"#,
    );
    client
        .petite_requete()
        .retrieve_tiny_query_schema(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/tiny-query/schema/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}
