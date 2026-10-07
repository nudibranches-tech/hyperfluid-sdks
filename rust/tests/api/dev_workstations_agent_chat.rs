// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_dev_workstation_agent_catalog() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"default_system_prompt":"sample","description":"sample","id":"sample","layout":"sample","name":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_catalog("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_files() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"name":"sample","path":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_files(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_models() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"sample","label":"sample","provider":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_models("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_modes() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"description":"sample","mode":"sample","name":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_modes("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes"]
    );
}

#[tokio::test]
async fn retrieve_dev_workstation_agent_permission_policy() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}"#,
    );
    client
        .dev_workstations_agent_chat()
        .retrieve_dev_workstation_agent_permission_policy(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"]);
}

#[tokio::test]
async fn update_dev_workstation_agent_permission_policy() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}"#,
    );
    client
        .dev_workstations_agent_chat()
        .update_dev_workstation_agent_permission_policy(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdatePermissionPolicyRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"]);
}

#[tokio::test]
async fn agent_permission_policy_reset_session_dev_workstation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .agent_permission_policy_reset_session_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session"]);
}

#[tokio::test]
async fn list_dev_workstation_agent_permissions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"sample","id":"sample","resources":["sample"],"session_id":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_permissions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_questions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"sample","questions":[{"custom":false,"header":"sample","multiple":true,"options":[{"description":"sample","label":"sample"}],"question":"sample"}],"session_id":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_questions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions"]
    );
}

#[tokio::test]
async fn reject_dev_workstation_agent_question() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .reject_dev_workstation_agent_question(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "rid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject"]);
}

#[tokio::test]
async fn reply_dev_workstation_agent_question() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .reply_dev_workstation_agent_question(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "rid",
            decode::<hyperfluid::models::QuestionReplyRequest>(r#"{"answers":[["sample"]]}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reply"]);
}

#[tokio::test]
async fn list_dev_workstation_agent_sessions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"created_at":"sample","id":"sample","title":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_sessions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"]
    );
}

#[tokio::test]
async fn create_dev_workstation_agent_session() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"catalog_id":"sample","id":"sample"}"#,
    );
    client
        .dev_workstations_agent_chat()
        .create_dev_workstation_agent_session(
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
async fn delete_dev_workstation_agent_session() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .delete_dev_workstation_agent_session(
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
async fn abort_dev_workstation_agent_session() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .abort_dev_workstation_agent_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort"]);
}

#[tokio::test]
async fn compact_dev_workstation_agent_session() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .compact_dev_workstation_agent_session(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact"]);
}

#[tokio::test]
async fn list_dev_workstation_agent_session_messages() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"user","session_id":"sample"}]"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_session_messages(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"]);
}

#[tokio::test]
async fn create_dev_workstation_agent_session_message() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .create_dev_workstation_agent_session_message(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
            decode::<hyperfluid::models::PostMessageRequest>(r#"{"content":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"]);
}

#[tokio::test]
async fn retrieve_dev_workstation_agent_session_message_part_content() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    client
        .dev_workstations_agent_chat()
        .retrieve_dev_workstation_agent_session_message_part_content(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
            "mid",
            "pid",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content"]);
}

#[tokio::test]
async fn reply_dev_workstation_agent_session_permission() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_agent_chat()
        .reply_dev_workstation_agent_session_permission(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "sid",
            "rid",
            decode::<hyperfluid::models::PermissionReplyRequest>(r#"{"reply":"once"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/permissions/rid/reply"]);
}

#[tokio::test]
async fn list_dev_workstation_agent_workspaces() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branches":["sample"],"current_branch":"sample","worktrees":[{"branch":"sample","is_main":false,"path":"sample"}]}"#,
    );
    client
        .dev_workstations_agent_chat()
        .list_dev_workstation_agent_workspaces(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces"]
    );
}

#[tokio::test]
async fn agent_workspaces_prepare_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branch":"sample","directory":"sample","repo":"sample","worktree":true}"#,
    );
    client
        .dev_workstations_agent_chat()
        .agent_workspaces_prepare_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SessionWorkspaceRequest>(
                r#"{"mode":"branch","repo":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare"]);
}
