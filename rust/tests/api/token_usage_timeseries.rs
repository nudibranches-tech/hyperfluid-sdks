// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_by_model() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"input_tokens":-9007199254740993,"model":"sample","output_tokens":-9007199254740993,"ts":9007199254740993}]"#,
    );
    client
        .token_usage()
        .timeseries()
        .list_by_model(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-model"]);
}

#[tokio::test]
async fn list_by_principal() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"input_tokens":-9007199254740993,"output_tokens":9007199254740993,"principal_id":"sample","principal_type":"sample","ts":-9007199254740993}]"#,
    );
    client
        .token_usage()
        .timeseries()
        .list_by_principal(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-principal"]);
}
