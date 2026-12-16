// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_organization_overview() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"attention":[{"id":"sample","kind":"nextflow","name":"sample","status":"running"}],"attention_total":9007199254740993,"counts":[{"failing":9007199254740993,"in_progress":9007199254740993,"kind":"forgejo_runner","running":9007199254740993,"stopped":-9007199254740993,"unknown":-9007199254740993}],"created_this_week":9007199254740993,"environments":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}],"organization_has_environments":true,"recent":[{"at":"2024-03-15T10:30:45.123+02:00","id":"sample","kind":"compute_dock","name":"sample"}]}"#,
    );
    client
        .inventory()
        .retrieve_organization_overview(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview"]
    );
}

#[tokio::test]
async fn list_organization_resources() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"items":[{"id":"sample","kind":"pipeline","name":"sample","owner_is_me":true,"status":"failing"}],"kinds":["container_app"],"page":-9007199254740993,"per_page":9007199254740993,"total":-9007199254740993}"#,
    );
    client
        .inventory()
        .list_organization_resources(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources"]
    );
}
