// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","singleton":true,"spec":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}]"#,
    );
    client.app_templates().list().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/app-templates"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","singleton":true,"spec":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}"#,
    );
    client
        .app_templates()
        .retrieve("name", "version")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/app-templates/name/version"]
    );
}

#[tokio::test]
async fn retrieve_crd() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .app_templates()
        .retrieve_crd("name", "version")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/app-templates/name/version/crd"]
    );
}
