// this file is @generated
use crate::mock;

#[tokio::test]
async fn preview_invitation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"email":"alice@example.com","expires_at":"2024-03-15T10:30:45.123+02:00","inviter_name":"sample","is_accepted":true,"is_declined":false,"is_expired":true,"organization_name":"sample","organization_slug":"sample"}"#,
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
