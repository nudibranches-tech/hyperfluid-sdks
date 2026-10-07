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
async fn delete_organization_harbor_registry_project_image() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .registry_views()
        .delete_organization_harbor_registry_project_image(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "image",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image"]);
}

#[tokio::test]
async fn delete_organization_harbor_registry_project_image_manifest() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .registry_views()
        .delete_organization_harbor_registry_project_image_manifest(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "image",
            "digest",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/manifests/digest"]);
}

#[tokio::test]
async fn retrieve_organization_harbor_registry_project_image_scan() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .registry_views()
        .retrieve_organization_harbor_registry_project_image_scan(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "image",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan"]);
}

#[tokio::test]
async fn scan_organization_harbor_registry_project_image() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .registry_views()
        .scan_organization_harbor_registry_project_image(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "image",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan"]);
}

#[tokio::test]
async fn list_organization_harbor_registry_project_image_tags() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"repository":"sample","tags":[{"digest":"sample","size_bytes":9007199254740993,"tag":"sample"}]}"#,
    );
    client
        .registry_views()
        .list_organization_harbor_registry_project_image_tags(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "image",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/tags"]);
}

#[tokio::test]
async fn retrieve_organization_harbor_registry_usage() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"approximate_size_bytes":-9007199254740993,"byte_usage_pending":true,"projects":[{"approximate_size_bytes":9007199254740993,"project":"sample","repository_count":9007199254740993,"tag_count":-9007199254740993}],"repository_count":-9007199254740993,"tag_count":9007199254740993}"#,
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
