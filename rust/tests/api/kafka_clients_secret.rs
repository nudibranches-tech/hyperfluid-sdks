// this file is @generated
use crate::mock;

#[tokio::test]
async fn reveal() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"audience":"sample","client_secret":"sample","keycloak_client_id":"sample","token_endpoint":"sample"}"#,
    );
    client
        .kafka_clients()
        .secret()
        .reveal("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/reveal"]
    );
}

#[tokio::test]
async fn rotate() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .kafka_clients()
        .secret()
        .rotate("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/rotate"]
    );
}
