// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_faker_table_structured() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","fields":[{"field_type":"sample","name":"sample"}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .faker_create_table_structured()
        .create_faker_table_structured(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateFakerTableStructuredRequest>(
                r#"{"fields":[{"field_type":"sample","name":"sample"}],"table_name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/structured"]);
}
