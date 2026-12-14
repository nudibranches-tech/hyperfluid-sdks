// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"current_path":"sample","secrets":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","scope":"user","secret_path":"sample","secret_type":"oci_registry_config","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}"#,
    );
    client
        .secrets()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.secrets().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateSecretRequestBody>(r#"{"name":"sample","secret_type":"plaintext","value":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets"]
    );
}

#[tokio::test]
async fn count() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"count":-9007199254740993}"#,
    );
    client
        .secrets()
        .count(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/count"]
    );
}

#[tokio::test]
async fn list_tags() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"tags":["sample"]}"#);
    client
        .secrets()
        .list_tags(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/tags"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .secrets()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .secrets()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateSecretRequestBody>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .secrets()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn retrieve_value() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"name":"sample","value":{"type":"plaintext","value":"sample"}}"#,
    );
    client
        .secrets()
        .retrieve_value(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6/value"]);
}
