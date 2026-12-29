// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"identity_providers":[{"alias":"sample","display_name":"sample","enforced_by_platform":true,"linked":true,"suspended_by_platform":false}],"mfa_required":true,"otp_authenticators":[{"id":"sample"}],"username":"sample"}"#,
    );
    client.account().retrieve().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/users/me/account"]);
}

#[tokio::test]
async fn list_users_connected_apps() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"id":"hfctl","sessions":[{"current":true,"id":"sample","last_access_at":"2023-12-31T23:59:59.999-05:30","started_at":"2023-12-31T23:59:59.999-05:30"}]}]"#,
    );
    client.account().list_users_connected_apps().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/users/me/connected-apps"]
    );
}

#[tokio::test]
async fn disconnect_my_app() {
    let (client, requests) = mock(204, None, r#""#);
    client.account().disconnect_my_app("app_id").await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/users/me/connected-apps/app_id"]
    );
}

#[tokio::test]
async fn delete_user_connected_app_session() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .account()
        .delete_user_connected_app_session("app_id", "session_id")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/users/me/connected-apps/app_id/sessions/session_id"]
    );
}

#[tokio::test]
async fn unlink_my_identity_provider() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .account()
        .unlink_my_identity_provider("alias")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/users/me/identity-providers/alias"]
    );
}

#[tokio::test]
async fn update_users_profile() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .account()
        .update_users_profile(decode::<hyperfluid::models::UpdateAccountProfile>(
            r#"{"first_name":"sample","last_name":"sample"}"#,
        ))
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/users/me/profile"]);
}

#[tokio::test]
async fn list_users_sessions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"clients":["sample"],"current":true,"id":"sample","last_access_at":"2023-12-31T23:59:59.999-05:30","started_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client.account().list_users_sessions().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/users/me/sessions"]);
}

#[tokio::test]
async fn revoke_my_other_sessions() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"revoked":-9007199254740993}"#,
    );
    client.account().revoke_my_other_sessions().await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/users/me/sessions"]
    );
}

#[tokio::test]
async fn revoke_my_session() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .account()
        .revoke_my_session("session_id")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["DELETE /api/v1/users/me/sessions/session_id"]
    );
}
