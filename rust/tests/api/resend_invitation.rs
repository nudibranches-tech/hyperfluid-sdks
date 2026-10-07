// this file is @generated
use crate::mock;

#[tokio::test]
async fn resend_organization_invitation() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .resend_invitation()
        .resend_organization_invitation(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/resend"]);
}
