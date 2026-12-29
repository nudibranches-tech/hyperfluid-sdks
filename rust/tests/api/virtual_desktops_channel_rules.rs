// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ceiling":{"clipboard_max_bytes":-9007199254740993,"families":[{"allowed":false,"family":"display"}],"file_max_bytes":9007199254740993},"effective":{"clipboard_max_bytes":-9007199254740993,"file_max_bytes":-9007199254740993,"rights":["drive_to_host"]},"revision":-9007199254740993,"rule":{"limits":{},"rights":["file_from_host"]}}"#,
    );
    client
        .virtual_desktops()
        .channel_rules()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ceiling":{"clipboard_max_bytes":-9007199254740993,"families":[{"allowed":false,"family":"display"}],"file_max_bytes":9007199254740993},"effective":{"clipboard_max_bytes":-9007199254740993,"file_max_bytes":-9007199254740993,"rights":["drive_to_host"]},"revision":-9007199254740993,"rule":{"limits":{},"rights":["file_from_host"]}}"#,
    );
    client
        .virtual_desktops()
        .channel_rules()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PutVirtualDesktopChannelRulesBody>(
                r#"{"revision":9007199254740993,"rights":["clipboard_from_host"]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules"]
    );
}
