// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn update_dev_workstation_agent_file() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"hash":"sample"}"#);
    client
        .dev_workstations_files()
        .update_dev_workstation_agent_file(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::WriteFileRequest>(
                r#"{"content":"sample","path":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file"]
    );
}

#[tokio::test]
async fn create_folder() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_files()
        .create_folder(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateFolderRequest>(r#"{"path":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/folder"]
    );
}
