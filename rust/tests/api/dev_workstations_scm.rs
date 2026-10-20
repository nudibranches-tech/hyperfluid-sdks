// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_dev_scm_repositories() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"clone_url":"sample","default_branch":"sample","full_name":"sample","html_url":"sample","private":true,"updated_at":"sample"}]"#,
    );
    client
        .dev_workstations_scm()
        .list_dev_scm_repositories(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"]
    );
}

#[tokio::test]
async fn list_scm_repositories() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"clone_url":"sample","default_branch":"sample","full_name":"sample","html_url":"sample","private":true,"updated_at":"sample"}]"#,
    );
    client
        .dev_workstations_scm()
        .list_scm_repositories(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"]
    );
}
