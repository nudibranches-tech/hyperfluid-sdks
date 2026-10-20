// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .ontology()
        .link_types()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.ontology().link_types().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateLinkTypeRequest>(r#"{"api_name":"sample","cardinality":"sample","display_name":"sample","source_object_type_id":"00000000-0000-0000-0000-000000000000","target_object_type_id":"00000000-0000-0000-0000-000000000000"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .ontology()
        .link_types()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ontology()
        .link_types()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .ontology()
        .link_types()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateLinkTypeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
