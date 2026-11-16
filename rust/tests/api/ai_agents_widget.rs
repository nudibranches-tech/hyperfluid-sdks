// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}"#,
    );
    client
        .ai_agents()
        .widget()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget"]);
}

#[tokio::test]
async fn enable() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}"#,
    );
    client
        .ai_agents()
        .widget()
        .enable(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AiAgentWidgetConfig>(r#"{"privacy_url":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}"#,
    );
    client
        .ai_agents()
        .widget()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AiAgentWidgetConfig>(r#"{"privacy_url":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget"]);
}

#[tokio::test]
async fn disable() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}"#,
    );
    client
        .ai_agents()
        .widget()
        .disable(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/disable"]);
}

#[tokio::test]
async fn rotate() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}"#,
    );
    client
        .ai_agents()
        .widget()
        .rotate(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/rotate"]);
}
