// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .app_instances()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances"]);
}

#[tokio::test]
async fn create_crd() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .app_instances()
        .create_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateAppInstanceCrdRequestBody>(
                r#"{"slug":"sample","template_name":"sample","template_version":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/crd"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .app_instances()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "slug",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .app_instances()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "slug",
            decode::<hyperfluid::models::PatchAppInstanceRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug"]);
}

#[tokio::test]
async fn delete_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .app_instances()
        .delete_crd(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "slug",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug/crd"]);
}
