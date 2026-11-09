// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}]"#,
    );
    client.organizations().list(None).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations"]);
}

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .organizations()
        .create_crd(decode::<hyperfluid::models::CreateOrganizationRequestBody>(
            r#"{"name":"sample","slug":"sample"}"#,
        ))
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/crd"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}"#,
    );
    client
        .organizations()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
    );
}

#[tokio::test]
async fn delete_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .organizations()
        .delete_crd("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"]
    );
}

#[tokio::test]
async fn update_logs_retention() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","slug":"sample"}"#,
    );
    client
        .organizations()
        .update_logs_retention(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetOrganizationLogsRetentionRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs-retention"]
    );
}

#[tokio::test]
async fn retrieve_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ai_agents":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"app_instances":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false},"catalogs":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"container_apps":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"dashboards":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"databases":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"dev_workstations":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"key_value_caches":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"message_queues":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"model_servings":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false},"nextflow":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"pipelines":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":true},"rabbitmqs":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":false},"registry_projects":{"count":9007199254740993,"harbors":["sample"],"is_org_wide":true},"sql_clusters":{"count":-9007199254740993,"harbors":["sample"],"is_org_wide":false}}"#,
    );
    client
        .organizations()
        .retrieve_overview("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview"]
    );
}
