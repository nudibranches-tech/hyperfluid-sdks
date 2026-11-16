// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn update() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"hash":"sample"}"#);
    client
        .dev_workstations_files()
        .file()
        .update(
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
async fn r#move() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations_files()
        .file()
        .r#move(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::MoveWorkstationPathRequest>(
                r#"{"from":"sample","to":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file/move"]
    );
}
