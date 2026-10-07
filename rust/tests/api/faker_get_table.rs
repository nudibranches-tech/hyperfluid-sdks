// this file is @generated
use crate::mock;

#[tokio::test]
async fn retrieve_data_container_faker_table() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"00000000-0000-0000-0000-000000000000","fields":[{"field_type":"sample","name":"sample"}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}}"#,
    );
    client
        .faker_get_table()
        .retrieve_data_container_faker_table(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["GET /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
