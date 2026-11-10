// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_organization_harbor_storage_budget() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budget":{},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}"#,
    );
    client
        .volume_backends()
        .retrieve_organization_harbor_storage_budget(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"]);
}

#[tokio::test]
async fn update_organization_harbor_storage_budget() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budget":{},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}"#,
    );
    client
        .volume_backends()
        .update_organization_harbor_storage_budget(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::HarborStorageBudget>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"]);
}

#[tokio::test]
async fn delete_organization_harbor_storage_budget() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .volume_backends()
        .delete_organization_harbor_storage_budget(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"]);
}

#[tokio::test]
async fn list_organization_storage_budgets() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budgets":[{"budget":{},"harbor_id":"00000000-0000-0000-0000-000000000000","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}]}"#,
    );
    client
        .volume_backends()
        .list_organization_storage_budgets("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budgets"]
    );
}

#[tokio::test]
async fn list_organization_storage_limits() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"backends":["sample"],"cells":[{"inert":false,"key":"sample","over_limit":true,"scope":"backend_product","status":"ok","unit":"sample"}],"harbors":[{"budget":{},"cells":[{"budget":-9007199254740993,"clipped":true,"effective":-9007199254740993,"key":"sample","over_limit":false,"scope":"total","status":"ok","usage":9007199254740993}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample"}],"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","products":["VirtualMachine"],"unplaced_gib":9007199254740993}"#,
    );
    client
        .volume_backends()
        .list_organization_storage_limits("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-limits"]
    );
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"catalogue":"Enforced","items":[{"access_modes":["ReadWriteOnce"],"display_name":"sample","id":"sample","is_default":false,"ready":false,"volume_modes":["Filesystem"]}]}"#,
    );
    client
        .volume_backends()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backends"]
    );
}
