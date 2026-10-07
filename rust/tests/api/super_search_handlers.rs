// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn search_data_dock() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"results":[{"record":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"score":-2.25,"sources":["sample"]}],"took_ms":9007199254740993,"total":-9007199254740993}"#,
    );
    client.super_search_handlers().search_data_dock("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::DataDockSearchRequest>(r#"{"catalog":"sample","columns":["sample"],"query":"sample","schema":"sample","table":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/search"]
    );
}
