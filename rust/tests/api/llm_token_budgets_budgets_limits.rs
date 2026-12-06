// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"limits":[{"budget_window":"month","limit_tokens":-9007199254740993,"scope":"sample"}]}"#,
    );
    client
        .llm_token_budgets()
        .budgets()
        .limits()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"limits":[{"budget_window":"month","limit_tokens":-9007199254740993,"scope":"sample"}]}"#,
    );
    client.llm_token_budgets().budgets().limits().update("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::SetSelfLimitsRequest>(r#"{"limits":[{"budget_window":"month","limit_tokens":9007199254740993,"scope":"sample"}]}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits"]);
}
