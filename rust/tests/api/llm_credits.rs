// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_sapience_credits() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"balance_micro_credits":-9007199254740993,"lifetime_granted_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .llm_credits()
        .list_organization_sapience_credits("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits"]
    );
}

#[tokio::test]
async fn list_organization_sapience_credits_budgets() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budgets":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2024-03-15T10:30:45.123+02:00","window":"daily"}]}"#,
    );
    client
        .llm_credits()
        .list_organization_sapience_credits_budgets(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"]);
}

#[tokio::test]
async fn update_organization_sapience_credits_budgets() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","limit_micro_credits":9007199254740993,"organization_id":"00000000-0000-0000-0000-000000000000","set_by":"platform","updated_at":"2023-12-31T23:59:59.999-05:30","window":"rolling4h"}"#,
    );
    client.llm_credits().update_organization_sapience_credits_budgets("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::SetKeyBudgetBody>(r#"{"api_key_id":"00000000-0000-0000-0000-000000000000","credits":9007199254740993,"window":"monthly"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"]);
}

#[tokio::test]
async fn delete_organization_sapience_credit_budget() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .llm_credits()
        .delete_organization_sapience_credit_budget(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn retrieve_organization_sapience_credits_by_model() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"models":[{"calls":-9007199254740993,"model_id":"sample","spent_micro_credits":9007199254740993}]}"#,
    );
    client
        .llm_credits()
        .retrieve_organization_sapience_credits_by_model(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/by-model"]);
}

#[tokio::test]
async fn retrieve_organization_sapience_credits_ledger() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"lines":[{"amount_micro_credits":-9007199254740993,"balance_after_micro_credits":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample"}],"total":9007199254740993}"#,
    );
    client
        .llm_credits()
        .retrieve_organization_sapience_credits_ledger(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/ledger"]);
}
