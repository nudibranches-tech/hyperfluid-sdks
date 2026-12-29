// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"tags":[{"kinds":[{"count":-9007199254740993,"kind":"virtual_machine"}],"tag":"sample","total":9007199254740993}],"truncated":true}"#,
    );
    client
        .tags()
        .list(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags"]
    );
}

#[tokio::test]
async fn list_resources() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"id":"sample","kind":"saved_query","name":"sample","scheduled":true,"tags":["sample"]}]}"#,
    );
    client
        .tags()
        .list_resources(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/resources"]
    );
}

#[tokio::test]
async fn rewrite() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"dry_run":false,"skipped":[{"count":-9007199254740993,"kind":"airflow"}],"updated":[{"count":9007199254740993,"kind":"backup_target"}]}"#,
    );
    client
        .tags()
        .rewrite(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::TagRewriteRequest>(
                r#"{"action":"merge","from":["sample"]}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/rewrite"]
    );
}
