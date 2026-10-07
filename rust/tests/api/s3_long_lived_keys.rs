// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_harbor_s3_keys() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"access_key_id":"sample","active":true,"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_generated":false,"is_platform_managed":true,"key_epoch":-123456789,"permissions":["sample"],"scopes":["sample"],"subject":"sample","tenant":"sample"}]"#,
    );
    client
        .s3_long_lived_keys()
        .list_harbor_s3_keys(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys"]
    );
}

#[tokio::test]
async fn create_harbor_s3_key() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access_key_id":"sample","endpoint":"sample","id":"00000000-0000-0000-0000-000000000000","key_epoch":123456789,"region":"sample","secret_access_key":"sample","tenant":"sample"}"#,
    );
    client
        .s3_long_lived_keys()
        .create_harbor_s3_key(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::IssueS3KeyRequest>(
                r#"{"service_account_id":"00000000-0000-0000-0000-000000000000"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys"]
    );
}

#[tokio::test]
async fn revoke_s3_key() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"also_revoked":["sample"],"effective_within_seconds":123456789,"id":"00000000-0000-0000-0000-000000000000","revoked_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .s3_long_lived_keys()
        .revoke_s3_key(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn create_harbor_scoped_s3_key() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"access_key_id":"sample","endpoint":"sample","id":"00000000-0000-0000-0000-000000000000","key_epoch":123456789,"permissions":["sample"],"region":"sample","scopes":["sample"],"secret_access_key":"sample","service_account_client_id":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","tenant":"sample"}"#,
    );
    client
        .s3_long_lived_keys()
        .create_harbor_scoped_s3_key(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::IssueScopedS3KeyRequest>(
                r#"{"permissions":["sample"],"scopes":[{"bucket":"sample"}]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/scoped-s3-keys"]
    );
}
