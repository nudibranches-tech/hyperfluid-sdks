// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_signup_page_settings() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"background_intensity":-2147483648,"intended_use_mode":"optional","intended_use_options":[{"key":"sample","label":"sample"}],"partner_logo_urls":["sample"],"requester_kind_mode":"required","requester_kind_options":[{"asks_org_name":true,"key":"sample","label":"sample"}],"size_options":[{"description":"sample","key":"sample","title":"sample"}],"use_case_mode":"hidden"}"#,
    );
    client
        .get_signup_page_settings()
        .list_signup_page_settings()
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/signup-page-settings"]
    );
}
