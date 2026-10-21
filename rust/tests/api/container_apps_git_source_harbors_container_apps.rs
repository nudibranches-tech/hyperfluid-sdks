// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn image_source_forgejo_credential() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"credential":"sample","replaced":true,"username":"sample"}"#,
    );
    client
        .container_apps_git_source()
        .harbors()
        .container_apps()
        .image_source_forgejo_credential(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::LinkForgejoCredentialRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/forgejo-credential"]);
}

#[tokio::test]
async fn preview_image_source() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"containers":["sample"],"ok":true}"#,
    );
    client.container_apps_git_source().harbors().container_apps().preview_image_source("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::PreviewImageSourceRequest>(r#"{"source":{"credential":{"name":"sample","type":"controlplane"},"provider":"github","repository":"sample"}}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/preview"]);
}

#[tokio::test]
async fn test_git_credential() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"ok":true,"truncated":true}"#,
    );
    client
        .container_apps_git_source()
        .harbors()
        .container_apps()
        .test_git_credential(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::TestGitCredentialRequest>(
                r#"{"credential":"sample","provider":"gitlab"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/test-credential"]);
}
