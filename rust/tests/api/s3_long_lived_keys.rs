// this file is @generated
use crate::{decode, mock};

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
