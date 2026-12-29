// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn code_list_organization_sessions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view"}]"#,
    );
    client
        .code()
        .sessions()
        .code_list_organization_sessions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"]
    );
}

#[tokio::test]
async fn code_list_sessions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view"}]"#,
    );
    client
        .code()
        .sessions()
        .code_list_sessions(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}"#,
    );
    client
        .code()
        .sessions()
        .create(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateCodeSessionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}"#,
    );
    client
        .code()
        .sessions()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .code()
        .sessions()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}"#,
    );
    client
        .code()
        .sessions()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateCodeSessionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn abort() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .code()
        .sessions()
        .abort(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/abort"]);
}

#[tokio::test]
async fn list_agents() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"description":"sample","mode":"sample","name":"sample"}]"#,
    );
    client
        .code()
        .sessions()
        .list_agents(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/agents"]);
}

#[tokio::test]
async fn list_changes() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"diff":"sample","files":[{"additions":-9007199254740993,"deletions":-9007199254740993,"path":"sample","status":"sample"}]}"#,
    );
    client
        .code()
        .sessions()
        .list_changes(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes"]);
}

#[tokio::test]
async fn list_commands() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"kind":"command","name":"sample","source":"sample"}]"#,
    );
    client
        .code()
        .sessions()
        .list_commands(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/commands"]);
}

#[tokio::test]
async fn compact() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .code()
        .sessions()
        .compact(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/compact"]);
}

#[tokio::test]
async fn retrieve_context() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cache_read":-9007199254740993,"cache_write":9007199254740993,"input":9007199254740993,"output":-9007199254740993,"reasoning":9007199254740993,"used_tokens":-9007199254740993}"#,
    );
    client
        .code()
        .sessions()
        .retrieve_context(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/context"]);
}

#[tokio::test]
async fn fork() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}"#,
    );
    client
        .code()
        .sessions()
        .fork(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ForkCodeSessionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/fork"]);
}

#[tokio::test]
async fn retrieve_network() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"always_allowed":["platform_api"],"blocked":[{"count":-9007199254740993,"destination":"sample","last_seen":"2023-12-31T23:59:59.999-05:30"}],"blocked_available":false,"lists":["sample"],"window_secs":9007199254740993}"#,
    );
    client
        .code()
        .sessions()
        .retrieve_network(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/network"]);
}

#[tokio::test]
async fn list_ports() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ports":[{"declared":false,"detected":false,"port":2147483647}],"skipped":[{"port":-123456789,"reason":"sample"}]}"#,
    );
    client
        .code()
        .sessions()
        .list_ports(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports"]);
}

#[tokio::test]
async fn update_preview_authorize() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .code()
        .sessions()
        .update_preview_authorize(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            1,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1"]);
}

#[tokio::test]
async fn pull_request() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branch":"sample","repository":"sample","url":"sample"}"#,
    );
    client
        .code()
        .sessions()
        .pull_request(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CodePullRequestRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-request"]);
}

#[tokio::test]
async fn list_resources() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"measured_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .code()
        .sessions()
        .list_resources(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources"]);
}

#[tokio::test]
async fn retry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}"#,
    );
    client
        .code()
        .sessions()
        .retry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"]);
}

#[tokio::test]
async fn retrieve_shell_output() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cursor":-9007199254740993,"output":"sample","skipped":false}"#,
    );
    client
        .code()
        .sessions()
        .retrieve_shell_output(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "command_id",
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/shell/command_id/output"]);
}
