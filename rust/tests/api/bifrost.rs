// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_features() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"full_text_search_enabled":false,"graphql_enabled":true,"mcp_enabled":false,"openapi_enabled":true,"postgresql_enabled":false,"vector_search_enabled":true}"#,
    );
    client.bifrost().list_features().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/bifrost/features"]);
}

#[tokio::test]
async fn retrieve_info() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"graphql_url_template":"sample","pgwire_endpoint":"sample","rest_url":"sample"}"#,
    );
    client.bifrost().retrieve_info().await.unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/bifrost/info"]);
}
