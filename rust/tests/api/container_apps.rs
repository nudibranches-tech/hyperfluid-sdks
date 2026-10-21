// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_caas_resource_tiers() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"tiers":[{"bonus_cpu_millis":-9007199254740993,"cpu_limit_millis":-9007199254740993,"cpu_request_millis":9007199254740993,"entitlement_cpu_millis":9007199254740993,"memory":"sample","tier":"nano"}]}"#,
    );
    client
        .container_apps()
        .list_caas_resource_tiers()
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/caas/resource-tiers"]
    );
}

#[tokio::test]
async fn test_oci_login() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"ok":true}"#);
    client
        .container_apps()
        .test_oci_login(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::TestOciLoginRequestBody>(
                r#"{"password":"sample","registry_url":"sample","username":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-oci-login"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ram_mib":-2147483648,"replicas":-123456789,"slug":"sample","storage_gib":2147483647,"tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","updated_ready_replicas":-2147483648,"updated_replicas":-123456789,"vcpu_millis":2147483647}"#,
    );
    client
        .container_apps()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ram_mib":-2147483648,"replicas":-123456789,"slug":"sample","storage_gib":2147483647,"tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","updated_ready_replicas":-2147483648,"updated_replicas":-123456789,"vcpu_millis":2147483647}"#,
    );
    client
        .container_apps()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PatchContainerAppRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_logs() {
    let (client, requests) = mock(200, Some("text/event-stream"), "data: sample\n\n");
    let mut stream = client
        .container_apps()
        .list_logs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    while let Some(event) = stream.next().await {
        event.unwrap();
    }
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"]);
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ram_mib":-2147483648,"replicas":-123456789,"slug":"sample","storage_gib":2147483647,"tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","updated_ready_replicas":-2147483648,"updated_replicas":-123456789,"vcpu_millis":2147483647}]"#,
    );
    client
        .container_apps()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps"]);
}

#[tokio::test]
async fn test_image_pull() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"ok":true}"#);
    client
        .container_apps()
        .test_image_pull(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::TestImagePullRequestBody>(
                r#"{"image_repository":"sample","image_tag":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-image-pull"]);
}
