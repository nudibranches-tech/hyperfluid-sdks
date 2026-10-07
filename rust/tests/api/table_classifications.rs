// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"classifications":[{"ai_generated":false,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","sensitivity":"restricted","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .table_classifications()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ai_generated":true,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"internal","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.table_classifications().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateTableClassificationBody>(r#"{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"restricted","table_fqdn":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications"]
    );
}

#[tokio::test]
async fn ai_classify() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"classified_count":-9007199254740993,"failed_count":9007199254740993,"results":[{"compliance_tags":["sample"],"confidence":-2.25,"reasoning":"sample","sensitivity":"internal","table_fqdn":"sample"}]}"#,
    );
    client.table_classifications().ai_classify("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::AiClassifyRequestBody>(r#"{"data_dock_id":"00000000-0000-0000-0000-000000000000","table_fqdns":["sample"]}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/ai-classify"]);
}

#[tokio::test]
async fn list_stats() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ai_classified_count":-9007199254740993,"classified_count":9007199254740993,"confidential_count":-9007199254740993,"financial_count":9007199254740993,"internal_count":-9007199254740993,"legal_count":9007199254740993,"manual_classified_count":-9007199254740993,"pci_count":9007199254740993,"phi_count":-9007199254740993,"pii_count":9007199254740993,"public_count":-9007199254740993,"restricted_count":9007199254740993,"total_tables":-9007199254740993}"#,
    );
    client
        .table_classifications()
        .list_stats("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/stats"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .table_classifications()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ai_generated":true,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"internal","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .table_classifications()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateTableClassificationBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
