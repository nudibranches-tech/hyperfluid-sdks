// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_dev_workstation_repositories() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}]"#,
    );
    client
        .dev_workstations_repositories()
        .list_dev_workstation_repositories("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"]
    );
}

#[tokio::test]
async fn create_dev_workstation_repository() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"cloned":false,"repository":{"dir":"sample","is_primary":true,"provider":"sample","repo_ref":"sample","url":"sample"}}"#,
    );
    client
        .dev_workstations_repositories()
        .create_dev_workstation_repository(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::WorkstationRepositoryInput>(r#"{"url":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"]
    );
}

#[tokio::test]
async fn delete_dev_workstation_repository() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_repositories()
        .delete_dev_workstation_repository(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
