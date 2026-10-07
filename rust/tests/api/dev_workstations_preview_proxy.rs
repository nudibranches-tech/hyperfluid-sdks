// this file is @generated
use crate::mock;

#[tokio::test]
async fn authorize_preview() {
    let (client, requests) = mock(200, Some("application/json"), r#"{}"#);
    client
        .dev_workstations_preview_proxy()
        .authorize_preview("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), 1)
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1"]
    );
}
