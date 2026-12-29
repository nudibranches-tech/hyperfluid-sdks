// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_organization_harbor_registry_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"repositories":[{"harbor":"sample","image":"sample","project":"sample","repository":"sample"}]}"#,
    );
    client
        .registry_views()
        .retrieve_organization_harbor_registry_catalog(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/catalog"]);
}

#[tokio::test]
async fn retrieve_organization_harbor_registry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"schedule":"sample","suspended":true}"#,
    );
    client
        .registry_views()
        .retrieve_organization_harbor_registry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc"]);
}

#[tokio::test]
async fn registry_organization_harbor() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .registry_views()
        .registry_organization_harbor(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc"]);
}

#[tokio::test]
async fn retrieve_organization_harbor_registry_usage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approximate_size_bytes":-9007199254740993,"byte_usage_pending":true,"projects":[{"approximate_size_bytes":-9007199254740993,"project":"sample","repository_count":9007199254740993,"tag_count":9007199254740993}],"repository_count":-9007199254740993,"tag_count":-9007199254740993}"#,
    );
    client
        .registry_views()
        .retrieve_organization_harbor_registry_usage(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/usage"]);
}
