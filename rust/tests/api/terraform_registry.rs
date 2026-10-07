// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_terraform() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"providers.v1":"sample"}"#,
    );
    client
        .terraform_registry()
        .retrieve_terraform()
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /.well-known/terraform.json"]
    );
}

#[tokio::test]
async fn download_artifact() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .terraform_registry()
        .download_artifact("version", "filename")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/terraform-provider/version/filename"]
    );
}

#[tokio::test]
async fn list_provider_versions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"versions":[{"platforms":[{"arch":"sample","os":"sample"}],"protocols":["sample"],"version":"sample"}]}"#,
    );
    client
        .terraform_registry()
        .list_provider_versions("namespace", "provider_type")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /v1/providers/namespace/provider_type/versions"]
    );
}

#[tokio::test]
async fn download() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"arch":"sample","download_url":"sample","filename":"sample","os":"sample","protocols":["sample"],"shasum":"sample","shasums_signature_url":"sample","shasums_url":"sample","signing_keys":{"gpg_public_keys":[{"ascii_armor":"sample","key_id":"sample"}]}}"#,
    );
    client
        .terraform_registry()
        .download("namespace", "provider_type", "version", "os", "arch")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /v1/providers/namespace/provider_type/version/download/os/arch"]
    );
}
