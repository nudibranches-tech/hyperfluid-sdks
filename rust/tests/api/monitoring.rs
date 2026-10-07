// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_ai_agent_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_ai_agent_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn list_airflow_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_airflow_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_bifrost_events() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"events":[{"ts":"sample"}],"range":"6h","start":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_bifrost_events(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/events"]);
}

#[tokio::test]
async fn retrieve_bifrost_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"distinct_principals":-9007199254740993,"distinct_tables":9007199254740993,"end":-9007199254740993,"error_rate":-0.000123456789,"range":"6h","start":-9007199254740993,"total_queries":-9007199254740993}"#,
    );
    client
        .monitoring()
        .retrieve_bifrost_overview(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/overview"]);
}

#[tokio::test]
async fn list_compute_dock_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_compute_dock_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_compute_dock_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_compute_dock_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn list_container_app_custom_metrics_names() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"names":["sample"],"range":"sample","resource_id":"sample"}"#,
    );
    client
        .monitoring()
        .list_container_app_custom_metrics_names(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/names"]);
}

#[tokio::test]
async fn custom_metrics_query_container_app() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"range":"sample","resource_id":"sample","series":[{"label":"sample","labels":{"alpha":"sample"},"points":[{"ts":9007199254740993}]}],"start":-9007199254740993,"step_seconds":9007199254740993,"truncated":false}"#,
    );
    client
        .monitoring()
        .custom_metrics_query_container_app(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CustomMetricsQueryRequest>(
                r#"{"query":"sample","range":"6h"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/query"]);
}

#[tokio::test]
async fn list_container_app_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_container_app_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_container_app_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_container_app_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn list_container_app_volumes() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"resource_id":"sample","volumes":[{"claim_name":"sample","mount_path":"sample","name":"sample","size":"sample"}]}"#,
    );
    client
        .monitoring()
        .list_container_app_volumes(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes"]);
}

#[tokio::test]
async fn list_data_dock_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_data_dock_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_data_dock_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_data_dock_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn list_dev_workstation_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_dev_workstation_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_dev_workstation_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_dev_workstation_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn retrieve_dev_workstation_setup_report() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"outcome":"succeeded","output_truncated":false,"script_output":["sample"]}"#,
    );
    client
        .monitoring()
        .retrieve_dev_workstation_setup_report(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/setup-report"]);
}

#[tokio::test]
async fn list_harbor_github_runner_egress_flows() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"flows":[{"count":-9007199254740993,"destination":"sample","kind":"identity","last_seen":"2024-03-15T10:30:45.123+02:00","verdict":"forwarded"}],"resource_id":"sample","resource_type":"sample","window_secs":9007199254740993}"#,
    );
    client
        .monitoring()
        .list_harbor_github_runner_egress_flows(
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
async fn list_harbor_github_runner_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_harbor_github_runner_logs(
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
async fn list_harbor_github_runner_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_harbor_github_runner_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/metrics"]);
}

#[tokio::test]
async fn list_hf_key_value_cach_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_hf_key_value_cach_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_hf_key_value_cach_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_hf_key_value_cach_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn list_kafka_service_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_kafka_service_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_kafka_service_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_kafka_service_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn list_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/logs"]
    );
}

#[tokio::test]
async fn list_managed_postgresql_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_managed_postgresql_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list_managed_postgresql_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_managed_postgresql_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"]);
}

#[tokio::test]
async fn list_model_serving_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_model_serving_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/model-servings/name/logs"]);
}

#[tokio::test]
async fn list_model_serving_metrics() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .list_model_serving_metrics(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/model-servings/name/metrics"]);
}

#[tokio::test]
async fn list_nextflow_run_logs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}"#,
    );
    client
        .monitoring()
        .list_nextflow_run_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn retrieve_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}"#,
    );
    client
        .monitoring()
        .retrieve_overview(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/overview"]
    );
}
