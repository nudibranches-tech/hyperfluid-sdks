// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_signup_page_copy() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"bundles":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"locale":"sample"}"#,
    );
    client
        .get_signup_page_copy()
        .retrieve_signup_page_copy("locale")
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/signup-page-copy/locale"]
    );
}
