// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .ai_agents()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.ai_agents().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateAiAgentRequest>(r#"{"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"}}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents"]
    );
}

#[tokio::test]
async fn list_capabilities() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"capabilities":[{"capability":"sample","default_enabled":false,"description":"sample","name":"sample","needs_data_source":false,"preamble":"sample","tools":["sample"]}]}"#,
    );
    client
        .ai_agents()
        .list_capabilities("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/capabilities"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .ai_agents()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ai_agents()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .ai_agents()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateAiAgentRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn ask() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"answer":"sample","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
    );
    client
        .ai_agents()
        .ask(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AskAiAgentRequest>(r#"{"question":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/ask"]);
}

#[tokio::test]
async fn list_mail_stats() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"enabled":false,"errors":9007199254740993,"ignored_senders":-9007199254740993,"received":-9007199254740993,"replied":9007199254740993}"#,
    );
    client
        .ai_agents()
        .list_mail_stats(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/mail-stats"]);
}

#[tokio::test]
async fn retrieve_memory() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .ai_agents()
        .retrieve_memory(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/memory"]);
}

#[tokio::test]
async fn list_sessions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"sessions":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","interface":"sample","last_activity_at":"2024-03-15T10:30:45.123+02:00","turns":9007199254740993}]}"#,
    );
    client
        .ai_agents()
        .list_sessions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions"]);
}

#[tokio::test]
async fn retrieve_session() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"turns":[{"content":"sample","created_at":"2023-12-31T23:59:59.999-05:30","role":"sample"}]}"#,
    );
    client
        .ai_agents()
        .retrieve_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_session() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ai_agents()
        .delete_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
