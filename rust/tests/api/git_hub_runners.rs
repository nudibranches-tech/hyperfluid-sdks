// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_organization_github_connections() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}]"#,
    );
    client
        .git_hub_runners()
        .list_organization_github_connections(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections"]
    );
}

#[tokio::test]
async fn create_organization_github_connection() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}"#,
    );
    client
        .git_hub_runners()
        .create_organization_github_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateGithubConnectionRequest>(
                r#"{"credential":{"kind":"pat","token":"sample"},"name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections"]
    );
}

#[tokio::test]
async fn update_organization_github_connection() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}"#,
    );
    client
        .git_hub_runners()
        .update_organization_github_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::UpdateGithubConnectionRequest>(
                r#"{"credential":{"kind":"pat","token":"sample"}}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name"]);
}

#[tokio::test]
async fn delete_organization_github_connection() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .git_hub_runners()
        .delete_organization_github_connection(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name"]);
}

#[tokio::test]
async fn list_organization_github_connection_targets() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"can_manage_runners":false,"kind":"user","login":"sample"}]"#,
    );
    client
        .git_hub_runners()
        .list_organization_github_connection_targets(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name/targets"]);
}

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"connection":"sample","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","max_runners":2147483647,"min_runners":-123456789,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":2147483647,"failed_runners":2147483647,"pending_runners":2147483647,"running_runners":2147483647}}]"#,
    );
    client
        .git_hub_runners()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners"]);
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection":"sample","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","max_runners":2147483647,"min_runners":-123456789,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":2147483647,"failed_runners":2147483647,"pending_runners":2147483647,"running_runners":2147483647}}"#,
    );
    client.git_hub_runners().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateGithubRunnerRequest>(r#"{"connection":"sample","name":"sample","scope":{"kind":"org","login":"sample"}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners"]);
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection":"sample","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","max_runners":2147483647,"min_runners":-123456789,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":2147483647,"failed_runners":2147483647,"pending_runners":2147483647,"running_runners":2147483647}}"#,
    );
    client
        .git_hub_runners()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .git_hub_runners()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"connection":"sample","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","max_runners":2147483647,"min_runners":-123456789,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":2147483647,"failed_runners":2147483647,"pending_runners":2147483647,"running_runners":2147483647}}"#,
    );
    client
        .git_hub_runners()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::UpdateGithubRunnerRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"]);
}
