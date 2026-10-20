// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branches":["sample"],"current_branch":"sample","worktrees":[{"branch":"sample","is_main":false,"path":"sample"}]}"#,
    );
    client
        .dev_workstations_agent_chat()
        .workspaces()
        .list(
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
async fn prepare() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branch":"sample","directory":"sample","repo":"sample","worktree":true}"#,
    );
    client
        .dev_workstations_agent_chat()
        .workspaces()
        .prepare(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SessionWorkspaceRequest>(
                r#"{"mode":"branch","repo":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare"]);
}
