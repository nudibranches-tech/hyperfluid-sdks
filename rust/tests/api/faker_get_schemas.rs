// this file is @generated
use crate::mock;

#[tokio::test]
async fn list_data_container_faker_schemas() {
    let (client, requests) = mock(
        200,
        Some("application/json"),
        r#"{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]}"#,
    );
    client
        .faker_get_schemas()
        .list_data_container_faker_schemas("3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap())
        .await
        .unwrap();
    assert_eq!(
        *requests.lock().unwrap(),
        ["GET /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas"]
    );
}
