// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_version() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"version":"sample"}"#);
    client.cli().retrieve_version().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/cli/version"]);
}

#[tokio::test]
async fn download_darwin_aarch64() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    client.cli().download_darwin_aarch64().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-darwin-aarch64"]
    );
}

#[tokio::test]
async fn download_darwin_aarch64_sha256() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client.cli().download_darwin_aarch64_sha256().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-darwin-aarch64.sha256"]
    );
}

#[tokio::test]
async fn download_darwin_x86() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    client.cli().download_darwin_x86().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-darwin-x86_64"]
    );
}

#[tokio::test]
async fn download_darwin_x86_sha256() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client.cli().download_darwin_x86_sha256().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-darwin-x86_64.sha256"]
    );
}

#[tokio::test]
async fn download_aarch64() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    client.cli().download_aarch64().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-linux-aarch64"]
    );
}

#[tokio::test]
async fn download_aarch64_sha256() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client.cli().download_aarch64_sha256().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-linux-aarch64.sha256"]
    );
}

#[tokio::test]
async fn download_x86() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    client.cli().download_x86().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-linux-x86_64"]
    );
}

#[tokio::test]
async fn download_x86_sha256() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client.cli().download_x86_sha256().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-linux-x86_64.sha256"]
    );
}

#[tokio::test]
async fn download_windows_x86() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    client.cli().download_windows_x86().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-windows-x86_64.exe"]
    );
}

#[tokio::test]
async fn download_windows_x86_sha256() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client.cli().download_windows_x86_sha256().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /downloads/hfctl-windows-x86_64.exe.sha256"]
    );
}

#[tokio::test]
async fn download_install_ps1() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client.cli().download_install_ps1().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /downloads/install.ps1"]);
}

#[tokio::test]
async fn download_install_sh() {
    let (client, requests) = mock(200, Some("text/plain"), r#"sample"#);
    client.cli().download_install_sh().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /downloads/install.sh"]);
}
