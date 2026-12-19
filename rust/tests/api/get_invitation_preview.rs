// this file is @generated
use crate::mock;

#[tokio::test]
async fn preview_invitation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"email":"alice@example.com","expires_at":"2023-12-31T23:59:59.999-05:30","inviter_name":"sample","is_accepted":false,"is_declined":true,"is_expired":false,"organization_name":"sample","organization_slug":"sample"}"#,
    );
    client
        .get_invitation_preview()
        .preview_invitation("token")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/invitations/token/preview"]
    );
}
