// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn register_invitation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .register_invitation()
        .register_invitation(
            "token",
            decode::<hyperfluid::models::RegisterInvitationRequest>(
                r#"{"first_name":"sample","last_name":"sample","password":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/invitations/token/register"]
    );
}
