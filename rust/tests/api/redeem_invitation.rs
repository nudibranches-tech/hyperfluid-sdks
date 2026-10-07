// this file is @generated
use crate::mock;

#[tokio::test]
async fn redeem_invitation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .redeem_invitation()
        .redeem_invitation("token")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/invitations/token/redeem"]
    );
}
