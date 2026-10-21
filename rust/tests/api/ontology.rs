// this file is @generated
use crate::{decode, mock};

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
