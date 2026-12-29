// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_organization_managed_postgresql_identity_login() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}"#,
    );
    client
        .managed_postgresql_identity_login()
        .retrieve_organization_managed_postgresql_identity_login(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login"]);
}

#[tokio::test]
async fn update_organization_managed_postgresql_identity_login_enrollment() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}"#,
    );
    client
        .managed_postgresql_identity_login()
        .update_organization_managed_postgresql_identity_login_enrollment(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::EnrollIdentityLoginRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment"]);
}

#[tokio::test]
async fn delete_organization_managed_postgresql_identity_login_enrollment() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .managed_postgresql_identity_login()
        .delete_organization_managed_postgresql_identity_login_enrollment(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment"]);
}

#[tokio::test]
async fn update_organization_managed_postgresql_identity_login_password() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}"#,
    );
    client.managed_postgresql_identity_login().update_organization_managed_postgresql_identity_login_password("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::IssueTemporaryPasswordRequest>(r#"{"password_id":"00000000-0000-0000-0000-000000000000","scram_verifier":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password"]);
}

#[tokio::test]
async fn revoke_managed_postgresql_temporary_password() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .managed_postgresql_identity_login()
        .revoke_managed_postgresql_temporary_password(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password"]);
}
