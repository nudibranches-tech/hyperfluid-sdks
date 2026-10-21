// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn list() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}]"#,
    );
    client
        .ontology()
        .action_types()
        .list("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"]
    );
}

#[tokio::test]
async fn create() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client.ontology().action_types().create("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(), decode::<hyperfluid::models::CreateActionTypeRequest>(r#"{"api_name":"sample","display_name":"sample","object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","operation":"sample"}"#)).await.unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"]
    );
}

#[tokio::test]
async fn retrieve() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .action_types()
        .retrieve(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ontology()
        .action_types()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .action_types()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdateActionTypeRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn execute() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"action_type_id":"00000000-0000-0000-0000-000000000000","executed":true,"message":"sample","operation":"sample"}"#,
    );
    client
        .ontology()
        .action_types()
        .execute(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::ExecuteActionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute"]);
}
