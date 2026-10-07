// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn retrieve_organization_doc_article() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"capability_ids":["sample"],"id":"sample","kind":"sample","locale":"sample","path":"sample","personas":["sample"],"reading_minutes":123456789,"related":["sample"],"services":["sample"],"source_paths":["sample"],"summary":"sample","title":"sample","verification":{"reviewed_at":"sample","runtime_verified":true,"status":"sample"},"markdown":"sample"}"#,
    );
    client
        .atlas()
        .retrieve_organization_doc_article(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "doc_id",
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/articles/doc_id"]
    );
}

#[tokio::test]
async fn retrieve_organization_doc_asset() {
    let (client, requests) = mock(200, Some("application/octet-stream"), r#"sample"#);
    client
        .atlas()
        .retrieve_organization_doc_asset(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "asset_id",
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assets/asset_id"]
    );
}

#[tokio::test]
async fn docs_assistant_organization() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"answer":"sample","sources":[{"document_id":"sample","excerpt":"sample","section_id":"sample","title":"sample"}],"status":"no_sources"}"#,
    );
    client
        .atlas()
        .docs_assistant_organization(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AtlasAssistantRequest>(r#"{"question":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assistant"]
    );
}

#[tokio::test]
async fn update_organization_doc_entry() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"expected_revision":9007199254740993,"kind":"progress","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_id":"00000000-0000-0000-0000-000000000000","revision":9007199254740993,"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .atlas()
        .update_organization_doc_entry(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AtlasSaveEntry>(
                r#"{"expected_revision":9007199254740993,"kind":"progress"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_organization_doc_entry_history() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"content":{"expected_revision":9007199254740993,"kind":"collection"},"created_at":"2023-12-31T23:59:59.999-05:30","revision":9007199254740993}]"#,
    );
    client
        .atlas()
        .list_organization_doc_entry_history(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history"]);
}

#[tokio::test]
async fn retrieve_organization_docs_manifest() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"articles":[{"capability_ids":["sample"],"id":"sample","kind":"sample","locale":"sample","path":"sample","personas":["sample"],"reading_minutes":-123456789,"related":["sample"],"services":["sample"],"source_paths":["sample"],"summary":"sample","title":"sample","verification":{"reviewed_at":"sample","runtime_verified":true,"status":"sample"}}],"personas":[{"id":"sample","label":{"en":"sample","fr":"sample"},"summary":{"en":"sample","fr":"sample"}}],"schema_version":-2147483648,"version":"sample"}"#,
    );
    client
        .atlas()
        .retrieve_organization_docs_manifest(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/manifest"]
    );
}

#[tokio::test]
async fn list_organization_docs() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"caller_id":"00000000-0000-0000-0000-000000000000","can_publish":true,"entries":[{"expected_revision":-9007199254740993,"kind":"collection","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_id":"00000000-0000-0000-0000-000000000000","revision":-9007199254740993,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .atlas()
        .list_organization_docs("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/me"]
    );
}

#[tokio::test]
async fn docs_search_organization() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"organization_content_available":false,"query":"sample","results":[{"doc_id":"sample","excerpt":"sample","kind":"sample","locale":"sample","score":2147483647,"section_id":"sample","summary":"sample","title":"sample"}],"total":9007199254740993}"#,
    );
    client
        .atlas()
        .docs_search_organization(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AtlasSearchRequest>(r#"{"query":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/search"]
    );
}
