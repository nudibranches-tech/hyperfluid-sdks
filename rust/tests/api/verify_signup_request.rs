// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn verify_signup_request() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .verify_signup_request()
        .verify_signup_request(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::VerifySignupRequestBody>(r#"{"code":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/signup-requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify"]
    );
}
