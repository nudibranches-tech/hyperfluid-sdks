// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(200, Some("application/json"), r#"["sample"]"#);
    client
        .dev_workstations()
        .terminals()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals"]
    );
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .dev_workstations()
        .terminals()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(200, Some("application/json"), r#"["sample"]"#);
    client
        .dev_workstations()
        .terminals()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "name",
            decode::<hyperfluid::models::RenameTerminalRequest>(r#"{"name":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"]
    );
}
