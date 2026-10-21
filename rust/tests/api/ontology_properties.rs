// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn delete() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .ontology()
        .properties()
        .delete(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}

#[tokio::test]
async fn update() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .ontology()
        .properties()
        .update(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::UpdatePropertyDefinitionRequest>(r#"{}"#),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
