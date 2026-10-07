// this file is @generated
use crate::mock;

#[tokio::test]
async fn delete_data_container_faker_table() {
    let (client, requests) = mock(204, None, r#""#);
    client
        .faker_delete_table()
        .delete_data_container_faker_table(
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
            "3fa85f64-5717-4562-b3fc-2c963f66afa6".parse().unwrap(),
        )
        .await
        .unwrap();
    assert_eq!(*requests.lock().unwrap(), ["DELETE /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
}
