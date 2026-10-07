// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn accept_invitation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .accept_invitation()
        .accept_invitation(
            "token",
            Some(decode::<hyperfluid::models::AcceptInvitationBody>(r#"{}"#)),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/invitations/token/accept"]
    );
}
