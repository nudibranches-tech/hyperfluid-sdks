// this file is @generated
use crate::mock;

#[tokio::test]
async fn create_invitation_link() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"expires_at":"2023-12-31T23:59:59.999-05:30","invite_url":"sample"}"#,
    );
    client
        .create_invitation_link()
        .create_invitation_link(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/link"]);
}
