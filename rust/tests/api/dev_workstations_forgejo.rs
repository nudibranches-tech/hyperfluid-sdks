// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_dev_forgejo_repositories() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"clone_url":"sample","default_branch":"sample","full_name":"sample"}]"#,
    );
    client
        .dev_workstations_forgejo()
        .list_dev_forgejo_repositories(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"]
    );
}

#[tokio::test]
async fn list_dev_forgejo_repository_branches() {
    let (client, requests) = mock(200, Some("application/json"), r#"["sample"]"#);
    client
        .dev_workstations_forgejo()
        .list_dev_forgejo_repository_branches(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "owner",
            "name",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/owner/name/branches"]);
}
