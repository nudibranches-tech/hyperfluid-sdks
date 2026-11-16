// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_platform_tools":false,"discord":{"state":{"configured":false,"settled":false}},"matrix":{"relogin_pending":false,"relogin_required":true,"state":{"configured":false,"settled":false}},"slack":{"state":{"configured":false,"settled":true}}}"#,
    );
    client
        .ai_agents()
        .channels()
        .matrix()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AiAgentMatrixChannelConfig>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/matrix"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_platform_tools":false,"discord":{"state":{"configured":false,"settled":false}},"matrix":{"relogin_pending":false,"relogin_required":true,"state":{"configured":false,"settled":false}},"slack":{"state":{"configured":false,"settled":true}}}"#,
    );
    client
        .ai_agents()
        .channels()
        .matrix()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/matrix"]);
}

#[tokio::test]
async fn relogin() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_platform_tools":false,"discord":{"state":{"configured":false,"settled":false}},"matrix":{"relogin_pending":false,"relogin_required":true,"state":{"configured":false,"settled":false}},"slack":{"state":{"configured":false,"settled":true}}}"#,
    );
    client
        .ai_agents()
        .channels()
        .matrix()
        .relogin(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/matrix/relogin"]);
}
