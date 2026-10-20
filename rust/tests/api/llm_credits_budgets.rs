// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budgets":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2024-03-15T10:30:45.123+02:00","window":"daily"}]}"#,
    );
    client
        .llm_credits()
        .budgets()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2023-12-31T23:59:59.999-05:30","window":"rolling4h"}"#,
    );
    client.llm_credits().budgets().update("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::SetKeyBudgetBody>(r#"{"api_key_id":"00000000-0000-0000-0000-000000000000","credits":9007199254740993,"window":"monthly"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .llm_credits()
        .budgets()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
