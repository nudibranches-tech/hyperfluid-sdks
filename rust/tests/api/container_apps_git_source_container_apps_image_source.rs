// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn check() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"requested_at":"sample"}"#,
    );
    client
        .container_apps_git_source()
        .container_apps()
        .image_source()
        .check(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/check"]);
}

#[tokio::test]
async fn detach() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .container_apps_git_source()
        .container_apps()
        .image_source()
        .detach(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            Some(decode::<hyperfluid::models::DetachImageSourceRequest>(
                r#"{}"#,
            )),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/detach"]);
}

#[tokio::test]
async fn sync() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"requested_at":"sample"}"#,
    );
    client
        .container_apps_git_source()
        .container_apps()
        .image_source()
        .sync(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SyncImageSourceRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/sync"]);
}

#[tokio::test]
async fn list_syncs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"attempts":-123456789,"first_seen_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"no_change","last_seen_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .container_apps_git_source()
        .container_apps()
        .image_source()
        .list_syncs(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/syncs"]);
}
