// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_flink_deployment_sql_catalogs() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"catalogs":["sample"]}"#);
    client
        .flink_sql()
        .list_flink_deployment_sql_catalogs("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/catalogs"]
    );
}

#[tokio::test]
async fn sql_deploy_flink_deployment() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}"#,
    );
    client
        .flink_sql()
        .sql_deploy_flink_deployment(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DeployFlinkSqlJobRequest>(
                r#"{"name":"sample","parallelism":123456789,"statement":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/deploy"]
    );
}
