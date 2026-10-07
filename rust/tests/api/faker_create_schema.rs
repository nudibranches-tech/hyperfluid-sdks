// this file is @generated
use crate::{decode, mock};

#[tokio::test]
async fn create_data_container_faker_schema() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}"#,
    );
    client
        .faker_create_schema()
        .create_data_container_faker_schema(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            decode::<hyperfluid::models::CreateFakerSchemaRequest>(
                r#"{"description":"sample","name":"sample"}"#,
            ),
        )
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas"]
    );
}
