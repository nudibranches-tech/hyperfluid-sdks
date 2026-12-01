// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"assistant","session_id":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .sessions()
        .messages()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .sessions()
        .messages()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
            decode::<hyperfluid::models::PostMessageRequest>(r#"{"content":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"]);
}

#[tokio::test]
async fn retrieve_part_content() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    assert_eq!(
        &client
            .dev_workstations_agent_chat()
            .sessions()
            .messages()
            .retrieve_part_content(
                "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
                "sid",
                "mid",
                "pid"
            )
            .await
            .unwrap()
            .bytes()
            .await
            .unwrap()[..],
        r#"sample"#.as_bytes()
    );
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content"]);
}
