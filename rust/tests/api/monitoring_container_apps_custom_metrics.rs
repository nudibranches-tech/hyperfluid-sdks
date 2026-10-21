// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_names() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"names":["sample"],"range":"sample","resource_id":"sample"}"#,
    );
    client
        .monitoring()
        .container_apps()
        .custom_metrics()
        .list_names(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/names"]);
}

#[tokio::test]
async fn query() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"end":-9007199254740993,"range":"sample","resource_id":"sample","series":[{"label":"sample","labels":{"alpha":"sample"},"points":[{"ts":9007199254740993}]}],"start":-9007199254740993,"step_seconds":9007199254740993,"truncated":false}"#,
    );
    client
        .monitoring()
        .container_apps()
        .custom_metrics()
        .query(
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
