// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":true,"type":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}"#,
    );
    client
        .pipelines()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines"]
    );
}

#[tokio::test]
async fn get_pipelines_stats() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"active":-9007199254740993,"by_type":[{"count":-9007199254740993,"type":"sample"}],"recent":[{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":false,"suspended":false,"type":"sample"}],"suspended":9007199254740993,"total":-9007199254740993}"#,
    );
    client
        .pipelines()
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
async fn test_imap_connection() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"message":"sample","success":true}"#,
    );
    client
        .pipelines()
        .test_imap_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::TestImapConnectionRequest>(
                r#"{"folder":"sample","host":"sample","port":2147483647,"username":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/test-imap-connection"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","groups":[{"fields":[{"copyable":false,"label":"sample","sensitive":false,"value":"sample"}],"title":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","schedule":"sample","status":true,"suspended":false,"type":"sample"}"#,
    );
    client
        .pipelines()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .pipelines()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .pipelines()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdatePipelineRequest>(r#"{"suspend":true}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_config() {
    let (client, requests) = mock(204, None, r#""#);
    client.pipelines().update_config("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::UpdatePipelineConfigRequest>(r#"{"type":"share_point","bucket_name":"sample","source":{"client_id":"sample","site_url":"sample","tenant_id":"sample"}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/config"]);
}

#[tokio::test]
async fn refresh_credentials() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"pipeline_id":"00000000-0000-0000-0000-000000000000","refreshed_at":"2024-03-15T10:30:45.123+02:00","sources":["sample"]}"#,
    );
    client
        .pipelines()
        .refresh_credentials(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refresh-credentials"]);
}

#[tokio::test]
async fn count_pipeline_refs() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client
        .pipelines()
        .count_pipeline_refs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refs"]);
}

#[tokio::test]
async fn resume() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .pipelines()
        .resume(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/resume"]);
}

#[tokio::test]
async fn list_runs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"runs":[{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .pipelines()
        .list_runs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs"]);
}

#[tokio::test]
async fn retrieve_run() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"run":{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}}"#,
    );
    client
        .pipelines()
        .retrieve_run(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_run_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .pipelines()
        .list_run_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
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
        .get_pipeline_stats(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats"]);
}

#[tokio::test]
async fn suspend() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .pipelines()
        .suspend(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/suspend"]);
}

#[tokio::test]
async fn trigger() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .pipelines()
        .trigger(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/trigger"]);
}

#[tokio::test]
async fn count_refs() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client
        .pipelines()
        .count_refs(decode::<hyperfluid::models::CountRefRequest>(r#"{}"#))
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/refs/count"]);
}

#[tokio::test]
async fn list_refs_list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"attempts":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","key":"sample","pipeline_checksum":"sample","pipeline_id":"00000000-0000-0000-0000-000000000000","status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client.pipelines().list_refs_list(None).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/refs/list"]);
}

#[tokio::test]
async fn update_ref() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attempts":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","key":"sample","pipeline_checksum":"sample","pipeline_id":"00000000-0000-0000-0000-000000000000","status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.pipelines().update_ref("key", decode::<hyperfluid::models::UpdateRefRequest>(r#"{"attempts":-9007199254740993,"key":"sample","pipeline_checksum":"sample","pipeline_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"skipped"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/refs/key"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":false,"type":"sample"}"#,
    );
    client.pipelines().create(decode::<hyperfluid::models::CreatePipelineRequestV2>(r#"{"type":"file_sorter","classification":{"labels":[{"type":"static","description":"sample","id":"sample"}],"model_name":"sample"},"destination":{},"metadata_storage":{"data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","schema_name":"sample","table_name":"sample"},"pipeline":{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","organization_slug":"sample"},"routing":{},"source":{"type":"data_container","data_container_id":"00000000-0000-0000-0000-000000000000"}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v2/pipelines"]);
}
