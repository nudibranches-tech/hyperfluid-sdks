// this file is @generated
use crate::mock;

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"cpu":"sample","gpu":-2147483648,"kind":"sample","memory":"sample","model_type":"sample","name":"sample","phase":"sample","runtime":"sample"}]"#,
    );
    client.shared_models().list().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/shared-models"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cpu":"sample","gpu":-2147483648,"kind":"sample","memory":"sample","model_type":"sample","name":"sample","phase":"sample","runtime":"sample"}"#,
    );
    client.shared_models().retrieve("name").await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/shared-models/name"]
    );
}
