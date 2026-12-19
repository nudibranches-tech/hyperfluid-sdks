// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_organization_invitation() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","email_status":"pending","expires_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","status":"sample"}"#,
    );
    client
        .create_invitation()
        .create_organization_invitation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateInvitationRequest>(
                r#"{"email":"alice@example.com"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations"]
    );
}
