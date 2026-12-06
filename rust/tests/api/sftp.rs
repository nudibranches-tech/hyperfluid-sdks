// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_harbor_sftp_accounts() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .sftp()
        .list_harbor_sftp_accounts("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts"]
    );
}

#[tokio::test]
async fn create_harbor_sftp_account() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.sftp().create_harbor_sftp_account("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateSftpAccountRequest>(r#"{"access":"read_only","authorized_keys":[{"public_key":"sample"}],"bucket":"sample","login":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts"]
    );
}

#[tokio::test]
async fn retrieve_harbor_sftp_account() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .sftp()
        .retrieve_harbor_sftp_account(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_harbor_sftp_account() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .sftp()
        .delete_harbor_sftp_account(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_harbor_sftp_account() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access":"read_only","authorized_keys":[{"created_at":"2024-03-15T10:30:45.123+02:00","fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_type":"sample","public_key":"sample"}],"bucket":"sample","created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","login":"sample","prefix":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","source_restriction_unenforceable":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .sftp()
        .update_harbor_sftp_account(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PatchSftpAccountRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn create_harbor_sftp_account_key() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","key_type":"sample","public_key":"sample"}"#,
    );
    client
        .sftp()
        .create_harbor_sftp_account_key(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::SftpKeyInput>(r#"{"public_key":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys"]);
}

#[tokio::test]
async fn delete_harbor_sftp_account_key() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .sftp()
        .delete_harbor_sftp_account_key(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_harbor_sftp_buckets() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"bucket":"sample","source_restrictions_enforceable":false,"zone_id":"sample"}]"#,
    );
    client
        .sftp()
        .list_harbor_sftp_buckets("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-buckets"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"public_exposure_available":false,"zones":[{"conditions":[{"status":"sample","type":"sample"}],"downloads_need_small_reads":false,"enabled":true,"host_key_fingerprints":["sample"],"host_keys_scannable":true,"source_restrictions_enforceable":false,"zone_id":"sample"}]}"#,
    );
    client
        .sftp()
        .retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp"]
    );
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"public_exposure_available":false,"zones":[{"conditions":[{"status":"sample","type":"sample"}],"downloads_need_small_reads":false,"enabled":true,"host_key_fingerprints":["sample"],"host_keys_scannable":true,"source_restrictions_enforceable":false,"zone_id":"sample"}]}"#,
    );
    client
        .sftp()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::PatchSftpSettingsRequest>(r#"{"exposure":"tcp_route"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp"]
    );
}
