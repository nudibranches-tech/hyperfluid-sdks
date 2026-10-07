// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_signup_request() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"id":"00000000-0000-0000-0000-000000000000"}"#,
    );
    client.create_signup_request().create_signup_request(decode::<hyperfluid::models::CreateSignupRequestBody>(r#"{"email":"alice@example.com","intended_use":"production","requested_size":"s","requester_kind":"company","use_case":"sample"}"#)).await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/signup-requests"]);
}
