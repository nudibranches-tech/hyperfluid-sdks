// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}"#,
    );
    client
        .yggdrasil()
        .style()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}"#,
    );
    client
        .yggdrasil()
        .style()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SaveStyleDraft>(r#"{"revision":-2147483648,"values":{}}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style"]);
}

#[tokio::test]
async fn update_editors() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}"#,
    );
    client
        .yggdrasil()
        .style()
        .update_editors(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SetStyleEditors>(r#"{"revision":123456789}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/editors"]);
}

#[tokio::test]
async fn export() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#,
    );
    client
        .yggdrasil()
        .style()
        .export(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/export"]);
}

#[tokio::test]
async fn list_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"action":"sample","changed_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]"#,
    );
    client
        .yggdrasil()
        .style()
        .list_history(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/history"]);
}

#[tokio::test]
async fn import() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"mapped":[{"path":"sample","token":"sample"}],"style":{"can_edit_style":false,"can_name_editors":false,"contrast":{"pairs":[{"bg":"surface-muted","fg":"info","min":0.1,"pass":false,"ratio":12345.6789012345}],"pass":true},"contrast_pairs":[{"bg":"surface","fg":"on-accent","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-2147483648,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":123456789}}"#,
    );
    client.yggdrasil().style().import("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::ImportStyle>(r#"{"document":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"revision":123456789}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/import"]);
}

#[tokio::test]
async fn update_logo() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}"#,
    );
    client.yggdrasil().style().update_logo("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::SetStyleLogo>(r#"{"data_base64":"SGVsbG8sIHdvcmxkIQ==","media_type":"image/svg+xml","revision":-2147483648}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/logo"]);
}

#[tokio::test]
async fn publish() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"published_at":"2024-03-15T10:30:45.123+02:00","published_by":"00000000-0000-0000-0000-000000000000","published_by_name":"sample","theme_sha256":"sample","version":2147483647,"contrast":{"pairs":[{"bg":"success","fg":"accent-strong","min":12345.6789012345,"pass":true,"ratio":0.1}],"pass":true},"ui_version":"sample","values":{}}"#,
    );
    client
        .yggdrasil()
        .style()
        .publish(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PublishStyle>(r#"{"revision":123456789}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/publish"]);
}
