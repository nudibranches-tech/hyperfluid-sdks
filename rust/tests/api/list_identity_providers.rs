// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_invitation_identity_providers() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"alias":"sample","display_name":"sample","enforced":false}]"#,
    );
    client
        .list_identity_providers()
        .list_invitation_identity_providers("token")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/invitations/token/identity-providers"]
    );
}
