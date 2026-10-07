// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_harbor_registry_projects() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","registry_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .registry_projects()
        .list_organization_harbor_registry_projects(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects"]);
}

#[tokio::test]
async fn create_organization_harbor_registry_project() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","registry_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .registry_projects()
        .create_organization_harbor_registry_project(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateRegistryProjectRequestBody>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects"]);
}

#[tokio::test]
async fn retrieve_organization_harbor_registry_project() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","registry_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .registry_projects()
        .retrieve_organization_harbor_registry_project(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_organization_harbor_registry_project() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .registry_projects()
        .delete_organization_harbor_registry_project(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
