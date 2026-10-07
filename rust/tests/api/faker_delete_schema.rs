// this file is @generated
use crate::mock;

#[tokio::test]
async fn delete_data_container_faker_schema() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .faker_delete_schema()
        .delete_data_container_faker_schema(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
