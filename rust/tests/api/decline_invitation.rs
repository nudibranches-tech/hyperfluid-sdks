// this file is @generated
use crate::mock;

#[tokio::test]
async fn decline_invitation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .decline_invitation()
        .decline_invitation("token")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/invitations/token/decline"]
    );
}
