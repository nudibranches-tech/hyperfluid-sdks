// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_dev_workstation_agent_git_branches() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branches":["sample"],"current":"sample"}"#,
    );
    client
        .dev_workstations_git_ops()
        .list_dev_workstation_agent_git_branches(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/branches"]
    );
}

#[tokio::test]
async fn agent_git_checkout_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branches":["sample"],"current":"sample"}"#,
    );
    client
        .dev_workstations_git_ops()
        .agent_git_checkout_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CheckoutRequest>(r#"{"branch":"sample"}"#),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/checkout"]
    );
}

#[tokio::test]
async fn agent_git_commit_dev_workstation() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"sha":"sample"}"#);
    client
        .dev_workstations_git_ops()
        .agent_git_commit_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CommitRequest>(r#"{"message":"sample"}"#),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/commit"]
    );
}

#[tokio::test]
async fn retrieve_dev_workstation_agent_git_diff() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"clean":false,"diff":"sample","files":[{"path":"sample","status":"sample"}]}"#,
    );
    client
        .dev_workstations_git_ops()
        .retrieve_dev_workstation_agent_git_diff(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/diff"]
    );
}

#[tokio::test]
async fn agent_git_discard_dev_workstation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_git_ops()
        .agent_git_discard_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::DiscardRequest>(r#"{"path":"sample"}"#),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/discard"]
    );
}

#[tokio::test]
async fn agent_git_dev_workstation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"branch":"sample","state":"sample","url":"sample"}"#,
    );
    client
        .dev_workstations_git_ops()
        .agent_git_dev_workstation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PrRequest>(r#"{"title":"sample"}"#),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/pr"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_git_prs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"checks":"failure","from_workstation":true,"head_ref":"sample","number":9007199254740993,"state":"sample","title":"sample","url":"sample"}]"#,
    );
    client
        .dev_workstations_git_ops()
        .list_dev_workstation_agent_git_prs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/prs"]
    );
}

#[tokio::test]
async fn list_dev_workstation_agent_git_repos() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"branch":"sample","cloned":true,"dir":"sample","dirty":true,"is_primary":true,"url":"sample"}]"#,
    );
    client
        .dev_workstations_git_ops()
        .list_dev_workstation_agent_git_repos(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/repos"]
    );
}
