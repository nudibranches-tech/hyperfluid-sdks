// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list_action_types() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .ontology()
        .list_action_types("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"]
    );
}

#[tokio::test]
async fn create_action_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.ontology().create_action_type("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateActionTypeRequest>(r#"{"api_name":"sample","display_name":"sample","object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","operation":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"]
    );
}

#[tokio::test]
async fn retrieve_action_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .retrieve_action_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_action_type() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ontology()
        .delete_action_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_action_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .update_action_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateActionTypeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn execute_action_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"action_type_id":"00000000-0000-0000-0000-000000000000","executed":true,"message":"sample","operation":"sample"}"#,
    );
    client
        .ontology()
        .execute_action_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ExecuteActionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute"]);
}

#[tokio::test]
async fn apply() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"link_types_created":-9007199254740993,"link_types_skipped":9007199254740993,"object_types_created":-9007199254740993,"object_types_skipped":9007199254740993,"properties_created":-9007199254740993,"properties_skipped":9007199254740993}"#,
    );
    client.ontology().apply("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::ApplyOntologyProposalRequest>(r#"{"catalog":"sample","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","proposal":{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]},"schema":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/apply"]
    );
}

#[tokio::test]
async fn assistant() {
    let (client, requests) = mock(200, Some("application/json"), r#"{"answer":"sample"}"#);
    client
        .ontology()
        .assistant(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::AssistantRequest>(r#"{"question":"sample"}"#),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/assistant"]
    );
}

#[tokio::test]
async fn generate() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]}"#,
    );
    client
        .ontology()
        .generate(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::GenerateOntologyRequest>(
                r#"{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/generate"]
    );
}

#[tokio::test]
async fn list_link_types() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}]"#,
    );
    client
        .ontology()
        .list_link_types("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"]
    );
}

#[tokio::test]
async fn create_link_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client.ontology().create_link_type("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateLinkTypeRequest>(r#"{"api_name":"sample","cardinality":"sample","display_name":"sample","source_object_type_id":"00000000-0000-0000-0000-000000000000","target_object_type_id":"00000000-0000-0000-0000-000000000000"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"]
    );
}

#[tokio::test]
async fn retrieve_link_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .ontology()
        .retrieve_link_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_link_type() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ontology()
        .delete_link_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_link_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}"#,
    );
    client
        .ontology()
        .update_link_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateLinkTypeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_object_types() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .ontology()
        .list_object_types("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types"]
    );
}

#[tokio::test]
async fn create_object_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .create_object_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateObjectTypeRequest>(
                r#"{"api_name":"sample","display_name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types"]
    );
}

#[tokio::test]
async fn retrieve_object_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"object_type":{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","display_name":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"},"properties":[{"api_name":"sample","created_at":"2023-12-31T23:59:59.999-05:30","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":true,"is_title":true,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .ontology()
        .retrieve_object_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete_object_type() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ontology()
        .delete_object_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_object_type() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .update_object_type(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateObjectTypeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn list_object_type_instances() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}"#,
    );
    client
        .ontology()
        .list_object_type_instances(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances"]);
}

#[tokio::test]
async fn retrieve_object_type_instance() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}"#,
    );
    client
        .ontology()
        .retrieve_object_type_instance(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "primary_key",
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key"]);
}

#[tokio::test]
async fn retrieve_object_type_instance_link() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}"#,
    );
    client
        .ontology()
        .retrieve_object_type_instance_link(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "primary_key",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            None,
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key/links/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn create_object_type_property() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .create_object_type_property(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreatePropertyDefinitionRequest>(
                r#"{"api_name":"sample","data_type":"sample","display_name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/properties"]);
}

#[tokio::test]
async fn delete_property() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ontology()
        .delete_property(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update_property() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .update_property(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdatePropertyDefinitionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
