// this file is @generated
use crate::{decode, mock};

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
