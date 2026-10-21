// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"sample","id":"sample","title":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .sessions()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"catalog_id":"sample","id":"sample"}"#,
    );
    client
        .dev_workstations_agent_chat()
        .sessions()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateSessionRequest>(r#"{"catalog_id":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .sessions()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid"]
    );
}

#[tokio::test]
async fn abort() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .sessions()
        .abort(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort"]);
}

#[tokio::test]
async fn compact() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .sessions()
        .compact(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact"]);
}

#[tokio::test]
async fn reply_permission() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .sessions()
        .reply_permission(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
            "rid",
            decode::<hyperfluid::models::PermissionReplyRequest>(r#"{"reply":"once"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/permissions/rid/reply"]);
}
